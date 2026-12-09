package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class g93 extends lob implements fv4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public g93(Object obj, gz2 gz2Var, byte b) {
        super(1, gz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final gz2 create(gz2 gz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new g93((tra) obj, gz2Var, (byte) 0);
            default:
                return new g93((ta3) obj, gz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        gz2 gz2Var = (gz2) obj;
        switch (b) {
            case 0:
                return ((g93) create(gz2Var)).invokeSuspend(whcVar);
            default:
                return ((g93) create(gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                whc whcVar = whc.a;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                        return whcVar;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                tra traVar = (tra) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) traVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = traVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) traVar.e.getValue()).getAll().isEmpty()) {
                        Context context = traVar.c;
                        String str2 = traVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            rra.a(context, str2);
                        } else {
                            File file = new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str2.concat(".xml"));
                            File file2 = new File(file.getPath() + ".bak");
                            file.delete();
                            file2.delete();
                        }
                    }
                    if (linkedHashSet != null) {
                        linkedHashSet.clear();
                    }
                    if (whcVar == c03Var) {
                        return c03Var;
                    }
                    return whcVar;
                }
                hu3.d("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        f7f.b(obj);
                        return obj;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                this.b = true;
                Object invoke = ((ta3) obj2).invoke(this);
                if (invoke == c03Var) {
                    return c03Var;
                }
                return invoke;
        }
    }
}

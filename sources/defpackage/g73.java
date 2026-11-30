package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class g73 extends oib implements rs4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public g73(Object obj, ix2 ix2Var, byte b) {
        super(1, ix2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final ix2 create(ix2 ix2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new g73((ama) obj, ix2Var, (byte) 0);
            default:
                return new g73((t83) obj, ix2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        ix2 ix2Var = (ix2) obj;
        switch (b) {
            case 0:
                return ((g73) create(ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((g73) create(ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        ey2 ey2Var = ey2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                xbc xbcVar = xbc.a;
                if (z) {
                    if (z) {
                        k0f.b(obj);
                        return xbcVar;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                ama amaVar = (ama) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) amaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = amaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) amaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = amaVar.c;
                        String str2 = amaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            yla.a(context, str2);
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
                    if (xbcVar == ey2Var) {
                        return ey2Var;
                    }
                    return xbcVar;
                }
                bv3.e("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k0f.b(obj);
                        return obj;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                this.b = true;
                Object invoke = ((t83) obj2).invoke(this);
                if (invoke == ey2Var) {
                    return ey2Var;
                }
                return invoke;
        }
    }
}

package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class ac3 extends bzb implements a15 {
    public final byte a;
    public boolean b;
    public final Object c;

    public ac3(Object obj, v13 v13Var, byte b) {
        super(1, v13Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final v13 create(v13 v13Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new ac3((i1b) obj, v13Var, (byte) 0);
            default:
                return new ac3((nd3) obj, v13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        v13 v13Var = (v13) obj;
        switch (b) {
            case 0:
                return ((ac3) create(v13Var)).invokeSuspend(etcVar);
            default:
                return ((ac3) create(v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                etc etcVar = etc.a;
                if (z) {
                    if (z) {
                        blf.b(obj);
                        return etcVar;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                i1b i1bVar = (i1b) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) i1bVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = i1bVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) i1bVar.e.getValue()).getAll().isEmpty()) {
                        Context context = i1bVar.c;
                        String str2 = i1bVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            g1b.a(context, str2);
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
                    if (etcVar == r23Var) {
                        return r23Var;
                    }
                    return etcVar;
                }
                fv3.e("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        blf.b(obj);
                        return obj;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                this.b = true;
                Object invoke = ((nd3) obj2).invoke(this);
                if (invoke == r23Var) {
                    return r23Var;
                }
                return invoke;
        }
    }
}

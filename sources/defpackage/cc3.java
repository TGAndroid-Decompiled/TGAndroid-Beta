package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class cc3 extends i0c implements c15 {
    public final byte a;
    public boolean b;
    public final Object c;

    public cc3(Object obj, x13 x13Var, byte b) {
        super(1, x13Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final x13 create(x13 x13Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new cc3((i2b) obj, x13Var, (byte) 0);
            default:
                return new cc3((pd3) obj, x13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        x13 x13Var = (x13) obj;
        switch (b) {
            case 0:
                return ((cc3) create(x13Var)).invokeSuspend(nucVar);
            default:
                return ((cc3) create(x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                nuc nucVar = nuc.a;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                        return nucVar;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                i2b i2bVar = (i2b) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) i2bVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = i2bVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) i2bVar.e.getValue()).getAll().isEmpty()) {
                        Context context = i2bVar.c;
                        String str2 = i2bVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            g2b.a(context, str2);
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
                    if (nucVar == t23Var) {
                        return t23Var;
                    }
                    return nucVar;
                }
                wo6.o("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                this.b = true;
                Object invoke = ((pd3) obj2).invoke(this);
                if (invoke == t23Var) {
                    return t23Var;
                }
                return invoke;
        }
    }
}

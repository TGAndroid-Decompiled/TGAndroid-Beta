package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class s93 extends fqb implements vv4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public s93(Object obj, qz2 qz2Var, byte b) {
        super(1, qz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final qz2 create(qz2 qz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new s93((bta) obj, qz2Var, (byte) 0);
            default:
                return new s93((fb3) obj, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        qz2 qz2Var = (qz2) obj;
        switch (b) {
            case 0:
                return ((s93) create(qz2Var)).invokeSuspend(qjcVar);
            default:
                return ((s93) create(qz2Var)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                qjc qjcVar = qjc.a;
                if (z) {
                    if (z) {
                        e9f.b(obj);
                        return qjcVar;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                bta btaVar = (bta) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) btaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = btaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) btaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = btaVar.c;
                        String str2 = btaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            zsa.a(context, str2);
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
                    if (qjcVar == m03Var) {
                        return m03Var;
                    }
                    return qjcVar;
                }
                wu3.d("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e9f.b(obj);
                        return obj;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                this.b = true;
                Object invoke = ((fb3) obj2).invoke(this);
                if (invoke == m03Var) {
                    return m03Var;
                }
                return invoke;
        }
    }
}

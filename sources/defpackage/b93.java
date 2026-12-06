package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.LinkedHashSet;
public final class b93 extends pnb implements av4 {
    public final byte a;
    public boolean b;
    public final Object c;

    public b93(Object obj, bz2 bz2Var, byte b) {
        super(1, bz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override
    public final bz2 create(bz2 bz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new b93((xqa) obj, bz2Var, (byte) 0);
            default:
                return new b93((oa3) obj, bz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        bz2 bz2Var = (bz2) obj;
        switch (b) {
            case 0:
                return ((b93) create(bz2Var)).invokeSuspend(chcVar);
            default:
                return ((b93) create(bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                chc chcVar = chc.a;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                        return chcVar;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                xqa xqaVar = (xqa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) xqaVar.e.getValue()).edit();
                LinkedHashSet<String> linkedHashSet = xqaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    for (String str : linkedHashSet) {
                        edit.remove(str);
                    }
                }
                if (edit.commit()) {
                    if (((SharedPreferences) xqaVar.e.getValue()).getAll().isEmpty()) {
                        Context context = xqaVar.c;
                        String str2 = xqaVar.d;
                        if (Build.VERSION.SDK_INT >= 24) {
                            vqa.a(context, str2);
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
                    if (chcVar == xz2Var) {
                        return xz2Var;
                    }
                    return chcVar;
                }
                du3.d("Unable to delete migrated keys from SharedPreferences.");
                return null;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i6f.b(obj);
                        return obj;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                this.b = true;
                Object invoke = ((oa3) obj2).invoke(this);
                if (invoke == xz2Var) {
                    return xz2Var;
                }
                return invoke;
        }
    }
}

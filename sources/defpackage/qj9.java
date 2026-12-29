package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class qj9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public qj9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(qj9[] qj9VarArr) {
        if (qj9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[qj9VarArr.length];
        for (int i = 0; i < qj9VarArr.length; i++) {
            qj9 qj9Var = qj9VarArr[i];
            qj9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(qj9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(qj9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = qj9Var.c.iterator();
                while (it.hasNext()) {
                    k20.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                pe.C(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}

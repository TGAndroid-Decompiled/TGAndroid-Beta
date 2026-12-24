package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class qk9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public qk9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(qk9[] qk9VarArr) {
        if (qk9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[qk9VarArr.length];
        for (int i = 0; i < qk9VarArr.length; i++) {
            qk9 qk9Var = qk9VarArr[i];
            qk9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(qk9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(qk9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = qk9Var.c.iterator();
                while (it.hasNext()) {
                    q10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                td.t(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}

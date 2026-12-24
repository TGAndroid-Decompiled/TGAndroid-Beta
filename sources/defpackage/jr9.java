package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class jr9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public jr9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(jr9[] jr9VarArr) {
        if (jr9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[jr9VarArr.length];
        for (int i = 0; i < jr9VarArr.length; i++) {
            jr9 jr9Var = jr9VarArr[i];
            jr9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(jr9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(jr9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = jr9Var.c.iterator();
                while (it.hasNext()) {
                    b30.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ue.C(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}

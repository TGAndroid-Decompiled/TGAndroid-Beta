package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class ne9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public ne9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(ne9[] ne9VarArr) {
        if (ne9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[ne9VarArr.length];
        for (int i = 0; i < ne9VarArr.length; i++) {
            ne9 ne9Var = ne9VarArr[i];
            ne9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(ne9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(ne9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = ne9Var.c.iterator();
                while (it.hasNext()) {
                    t00.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                qr.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}

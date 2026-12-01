package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class je9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public je9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(je9[] je9VarArr) {
        if (je9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[je9VarArr.length];
        for (int i = 0; i < je9VarArr.length; i++) {
            je9 je9Var = je9VarArr[i];
            je9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(je9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(je9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = je9Var.c.iterator();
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

package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class me9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public me9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(me9[] me9VarArr) {
        if (me9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[me9VarArr.length];
        for (int i = 0; i < me9VarArr.length; i++) {
            me9 me9Var = me9VarArr[i];
            me9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(me9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(me9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = me9Var.c.iterator();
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

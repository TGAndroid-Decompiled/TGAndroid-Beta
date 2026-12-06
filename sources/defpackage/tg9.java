package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class tg9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public tg9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(tg9[] tg9VarArr) {
        if (tg9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[tg9VarArr.length];
        for (int i = 0; i < tg9VarArr.length; i++) {
            tg9 tg9Var = tg9VarArr[i];
            tg9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(tg9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(tg9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = tg9Var.c.iterator();
                while (it.hasNext()) {
                    m10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                js.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}

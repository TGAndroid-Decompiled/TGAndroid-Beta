package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class df9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public df9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(df9[] df9VarArr) {
        if (df9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[df9VarArr.length];
        for (int i = 0; i < df9VarArr.length; i++) {
            df9 df9Var = df9VarArr[i];
            df9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(df9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(df9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = df9Var.c.iterator();
                while (it.hasNext()) {
                    h10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                es.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}

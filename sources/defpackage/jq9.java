package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class jq9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public jq9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(jq9[] jq9VarArr) {
        if (jq9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[jq9VarArr.length];
        for (int i = 0; i < jq9VarArr.length; i++) {
            jq9 jq9Var = jq9VarArr[i];
            jq9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(jq9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(jq9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = jq9Var.c.iterator();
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

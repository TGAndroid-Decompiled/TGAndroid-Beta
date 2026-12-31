package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class ge9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public ge9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(ge9[] ge9VarArr) {
        if (ge9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[ge9VarArr.length];
        for (int i = 0; i < ge9VarArr.length; i++) {
            ge9 ge9Var = ge9VarArr[i];
            ge9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(ge9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(ge9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = ge9Var.c.iterator();
                while (it.hasNext()) {
                    f20.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                re.C(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}

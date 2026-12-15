package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class n9d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final o9d e;

    public n9d(o9d o9dVar, String str) {
        this.e = o9dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n9d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        o9d o9dVar = this.e;
        if (str != null) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                ss9.r(strArr[0], sb);
            }
            o9dVar.x = true;
            o9dVar.y = strArr[0];
            String str2 = strArr[1];
            o9dVar.E = str2;
            if (str2.equals("hls")) {
                o9dVar.I = true;
            }
            if (o9dVar.s) {
                o9dVar.i();
            }
            o9dVar.j(false, true);
            o9dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            o9dVar.h();
        }
    }
}

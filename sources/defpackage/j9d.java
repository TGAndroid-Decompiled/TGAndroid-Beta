package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class j9d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final k9d e;

    public j9d(k9d k9dVar, String str) {
        this.e = k9dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j9d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        k9d k9dVar = this.e;
        if (str != null) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                ps9.r(strArr[0], sb);
            }
            k9dVar.x = true;
            k9dVar.y = strArr[0];
            String str2 = strArr[1];
            k9dVar.E = str2;
            if (str2.equals("hls")) {
                k9dVar.I = true;
            }
            if (k9dVar.s) {
                k9dVar.i();
            }
            k9dVar.j(false, true);
            k9dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            k9dVar.h();
        }
    }
}

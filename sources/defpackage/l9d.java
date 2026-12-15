package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class l9d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final m9d e;

    public l9d(m9d m9dVar, String str) {
        this.e = m9dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        m9d m9dVar = this.e;
        if (str != null) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                qs9.r(strArr[0], sb);
            }
            m9dVar.x = true;
            m9dVar.y = strArr[0];
            String str2 = strArr[1];
            m9dVar.E = str2;
            if (str2.equals("hls")) {
                m9dVar.I = true;
            }
            if (m9dVar.s) {
                m9dVar.i();
            }
            m9dVar.j(false, true);
            m9dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            m9dVar.h();
        }
    }
}

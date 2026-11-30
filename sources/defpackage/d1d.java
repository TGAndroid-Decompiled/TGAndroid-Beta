package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class d1d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final e1d e;

    public d1d(e1d e1dVar, String str) {
        this.e = e1dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d1d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        e1d e1dVar = this.e;
        if (str != null) {
            if (g11.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                ck9.s(strArr[0], sb);
            }
            e1dVar.x = true;
            e1dVar.y = strArr[0];
            String str2 = strArr[1];
            e1dVar.E = str2;
            if (str2.equals("hls")) {
                e1dVar.I = true;
            }
            if (e1dVar.s) {
                e1dVar.i();
            }
            e1dVar.j(false, true);
            e1dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            e1dVar.h();
        }
    }
}

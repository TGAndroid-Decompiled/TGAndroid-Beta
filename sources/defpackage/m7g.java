package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class m7g extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final n7g e;

    public m7g(n7g n7gVar, String str) {
        this.e = n7gVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m7g.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        n7g n7gVar = this.e;
        if (str != null) {
            if (n21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                dd8.q(strArr[0], sb);
            }
            n7gVar.x = true;
            n7gVar.y = strArr[0];
            String str2 = strArr[1];
            n7gVar.H = str2;
            if (str2.equals("hls")) {
                n7gVar.L = true;
            }
            if (n7gVar.s) {
                n7gVar.i();
            }
            n7gVar.j(false, true);
            n7gVar.j0.d(true, true);
        } else if (!isCancelled()) {
            n7gVar.h();
        }
    }
}

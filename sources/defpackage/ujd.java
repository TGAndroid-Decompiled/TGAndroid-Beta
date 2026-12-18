package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class ujd extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final vjd e;

    public ujd(vjd vjdVar, String str) {
        this.e = vjdVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujd.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        vjd vjdVar = this.e;
        if (str != null) {
            if (g31.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                le9.s(strArr[0], sb);
            }
            vjdVar.x = true;
            vjdVar.y = strArr[0];
            String str2 = strArr[1];
            vjdVar.H = str2;
            if (str2.equals("hls")) {
                vjdVar.L = true;
            }
            if (vjdVar.s) {
                vjdVar.i();
            }
            vjdVar.j(false, true);
            vjdVar.j0.d(true, true);
        } else if (!isCancelled()) {
            vjdVar.h();
        }
    }
}

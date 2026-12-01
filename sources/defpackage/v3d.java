package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class v3d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final w3d e;

    public v3d(w3d w3dVar, String str) {
        this.e = w3dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v3d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        w3d w3dVar = this.e;
        if (str != null) {
            if (r11.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                jm9.r(strArr[0], sb);
            }
            w3dVar.x = true;
            w3dVar.y = strArr[0];
            String str2 = strArr[1];
            w3dVar.E = str2;
            if (str2.equals("hls")) {
                w3dVar.I = true;
            }
            if (w3dVar.s) {
                w3dVar.i();
            }
            w3dVar.j(false, true);
            w3dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            w3dVar.h();
        }
    }
}

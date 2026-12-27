package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class vk2 implements RemoteViewsService.RemoteViewsFactory {
    public ArrayList a;
    public Context b;
    public int c;
    public k5 d;
    public Paint e;
    public RectF f;
    public fv6 g;
    public fv6 h;
    public boolean i;

    @Override
    public final int getCount() {
        if (this.i) {
            return 1;
        }
        return this.a.size() + 1;
    }

    @Override
    public final long getItemId(int i) {
        return i;
    }

    @Override
    public final RemoteViews getLoadingView() {
        return null;
    }

    @Override
    public final android.widget.RemoteViews getViewAt(int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk2.getViewAt(int):android.widget.RemoteViews");
    }

    @Override
    public final int getViewTypeCount() {
        return 2;
    }

    @Override
    public final boolean hasStableIds() {
        return true;
    }

    @Override
    public final void onCreate() {
        a.v();
    }

    @Override
    public final void onDataSetChanged() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        fv6 fv6Var = this.h;
        fv6Var.b();
        k5 k5Var = this.d;
        if (k5Var != null) {
            int i = k5Var.a;
            if (mfe.h(i).o()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                fv6 fv6Var2 = new fv6();
                at7 b0 = at7.b0(i);
                int i2 = this.c;
                fv6 fv6Var3 = this.g;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                b0.a.b(new js7(b0, i2, arrayList, 0, fv6Var3, fv6Var2, arrayList3, arrayList2, countDownLatch));
                try {
                    countDownLatch.await();
                } catch (Exception e) {
                    b0.p(e, true);
                }
                kq7.w1(i).q4(arrayList2, true);
                kq7.w1(i).j4(arrayList3, true);
                fv6Var.b();
                int m = fv6Var2.m();
                for (int i3 = 0; i3 < m; i3++) {
                    fv6Var.k(fv6Var2.j(i3), new vh7(k5Var.a, (TLRPC.Message) fv6Var2.n(i3), (fv6) null, (fv6) null, false, true));
                }
            }
        }
    }

    @Override
    public final void onDestroy() {
    }
}

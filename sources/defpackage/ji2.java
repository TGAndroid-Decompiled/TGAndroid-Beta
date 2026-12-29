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
public final class ji2 implements RemoteViewsService.RemoteViewsFactory {
    public ArrayList a;
    public Context b;
    public int c;
    public j5 d;
    public Paint e;
    public RectF f;
    public sp6 g;
    public sp6 h;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji2.getViewAt(int):android.widget.RemoteViews");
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
        sp6 sp6Var = this.h;
        sp6Var.b();
        j5 j5Var = this.d;
        if (j5Var != null) {
            int i = j5Var.a;
            if (t9f.h(i).o()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                sp6 sp6Var2 = new sp6();
                cn7 c0 = cn7.c0(i);
                int i2 = this.c;
                sp6 sp6Var3 = this.g;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                c0.a.b(new jm7(c0, i2, arrayList, 0, sp6Var3, sp6Var2, arrayList3, arrayList2, countDownLatch));
                try {
                    countDownLatch.await();
                } catch (Exception e) {
                    c0.p(e, true);
                }
                mk7.w1(i).o4(arrayList2, true);
                mk7.w1(i).h4(arrayList3, true);
                sp6Var.b();
                int m = sp6Var2.m();
                for (int i3 = 0; i3 < m; i3++) {
                    sp6Var.k(sp6Var2.j(i3), new dc7(j5Var.a, (TLRPC.Message) sp6Var2.n(i3), (sp6) null, (sp6) null, false, true));
                }
            }
        }
    }

    @Override
    public final void onDestroy() {
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class s7b extends LinearLayout implements nu7 {
    public final int a;
    public final crc b;
    public final r7b c;
    public final FrameLayout d;
    public final vsa e;
    public final long f;

    public s7b(Context context, int i, boolean z, long j, int i2, ewb ewbVar, vsa vsaVar) {
        super(context);
        crc bf9Var;
        bf9 bf9Var2;
        int i3;
        this.e = vsaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (vsaVar == null) {
            bf9Var = new crc(context, null);
        } else {
            bf9Var = new bf9(context, ewbVar, vsaVar);
        }
        crc crcVar = bf9Var;
        this.b = crcVar;
        r7b r7bVar = new r7b(context, i, z, j, i2, ewbVar);
        this.c = r7bVar;
        if (vsaVar == null) {
            bf9Var2 = null;
        } else {
            bf9Var2 = (bf9) crcVar;
        }
        r7bVar.g = bf9Var2;
        crcVar.setAdapter(r7bVar);
        if (vsaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = crcVar.k(i3, true);
        View view = new View(context);
        hxb.h(jwb.d7, ewbVar, view);
        if (vsaVar == null) {
            this.d = null;
            addView(k, b1f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(b1f.z(-1.0f), b1f.z(1.0f / am.p)));
            setBackgroundColor(jwb.w0(jwb.h5, ewbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
            frameLayout.addView(k, b1f.e(-1, 48, 48));
        }
        addView(crcVar, b1f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        crc crcVar = this.b;
        vsa vsaVar = this.e;
        r7b r7bVar = this.c;
        if (vsaVar == null) {
            r7bVar.i();
            crcVar.l(z);
            return;
        }
        ArrayList arrayList = r7bVar.i;
        ArrayList arrayList2 = r7bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((ggc) arrayList.get(i3)).A;
        }
        View currentView = crcVar.getCurrentView();
        if (currentView instanceof q7b) {
            i = ((q7b) currentView).d;
        } else {
            i = 0;
        }
        r7bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((ggc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            crcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((ggc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            crcVar.setPosition(i6);
            crcVar.I();
            crcVar.l(false);
            vsaVar.s();
        } else if (!z) {
            crcVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ru7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ye9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof q7b)) {
            return null;
        }
        return ((q7b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public crc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        ru7 f = ru7.f(this.a);
        if (this.f == 0) {
            i = ru7.C3;
        } else {
            i = ru7.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        ru7 f = ru7.f(this.a);
        if (this.f == 0) {
            i = ru7.C3;
        } else {
            i = ru7.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(y35 y35Var) {
        View[] viewPages;
        if (y35Var != null) {
            r7b r7bVar = this.c;
            if (r7bVar.h != y35Var) {
                r7bVar.h = y35Var;
                crc crcVar = this.b;
                y35Var.c(crcVar);
                for (View view : crcVar.getViewPages()) {
                    if (view instanceof q7b) {
                        y35Var.b(((q7b) view).a);
                    }
                }
            }
        }
    }
}

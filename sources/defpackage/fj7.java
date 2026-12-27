package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fj7 extends FrameLayout implements hrd {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final bf0 d;
    public final i5b e;
    public final int f;
    public final boolean h;
    public final it4 n;
    public boolean r;
    public esd s;
    public int w;

    public fj7(Context context, int i, vh7 vh7Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!vh7Var.s4() && !vh7.d5(vh7Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        it4 it4Var = new it4(context, null);
        this.n = it4Var;
        it4Var.e(ord.A8, ord.c6, -1);
        it4Var.setViewType(13);
        it4Var.setIsSingleCell(false);
        addView(it4Var, tzg.c(-1.0f, -2));
        i5b i5bVar = new i5b(context);
        this.e = i5bVar;
        i5bVar.setTextSize(16);
        i5bVar.setEllipsizeByGradient(true);
        i5bVar.setRightPadding(an.M(62.0f));
        addView(i5bVar, tzg.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context, false);
        this.d = bf0Var;
        bf0Var.setStyle(11);
        bf0Var.setAvatarsTextSize(an.M(22.0f));
        addView(bf0Var, tzg.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        qsd.W(i5bVar, ord.y8, null);
        ?? tLMethod = new TLMethod();
        tLMethod.msg_id = vh7Var.i1();
        tLMethod.peer = kq7.w1(i).n1(vh7.E0(vh7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, tzg.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232313;
        } else {
            i2 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        qsd.x(this, mutate, ord.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        bf0Var.setAlpha(0.0f);
        i5bVar.setAlpha(0.0f);
        TLRPC.Peer peer = vh7Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ai(this, j, i, chat));
        int v0 = ord.v0(null, ord.C5, false);
        this.w = v0;
        setBackground(ord.W(v0, 6, 0));
        setEnabled(false);
    }

    public final oo9 a() {
        esd esdVar = this.s;
        if (esdVar != null) {
            return esdVar;
        }
        esd esdVar2 = new esd(getContext(), null, (byte) 9);
        this.s = esdVar2;
        getContext();
        esdVar2.setLayoutManager(new xh6());
        this.s.i(new kt(this, (byte) 10));
        this.s.setAdapter(new zc(this, (byte) 8));
        return this.s;
    }

    public final void b() {
        boolean z;
        bf0 bf0Var;
        String str;
        ArrayList arrayList = this.c;
        if (arrayList.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        setEnabled(z);
        int i = 0;
        while (true) {
            bf0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                bf0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                bf0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            bf0Var.setTranslationX(an.M(24.0f));
        } else if (arrayList.size() == 2) {
            bf0Var.setTranslationX(an.M(12.0f));
        } else {
            bf0Var.setTranslationX(0.0f);
        }
        int M = an.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        i5b i5bVar = this.e;
        i5bVar.setRightPadding(M);
        bf0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            i5bVar.l(b03.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            i5bVar.l(qo6.M0(2131747693, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            i5bVar.l(qo6.G(arrayList2.size(), str, new Object[0]), false);
        }
        i5bVar.animate().alpha(1.0f).setDuration(220L).start();
        bf0Var.animate().alpha(1.0f).setDuration(220L).start();
        it4 it4Var = this.n;
        it4Var.animate().alpha(0.0f).setDuration(220L).setListener(new pp4(it4Var)).start();
        esd esdVar = this.s;
        if (esdVar != null) {
            esdVar.getAdapter();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        boolean z = true;
        this.r = true;
        it4 it4Var = this.n;
        if (it4Var.getVisibility() != 0) {
            z = false;
        }
        i5b i5bVar = this.e;
        i5bVar.setVisibility(8);
        if (z) {
            it4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            it4Var.getLayoutParams().width = getMeasuredWidth();
            it4Var.setVisibility(0);
        }
        i5bVar.setVisibility(0);
        i5bVar.getLayoutParams().width = getMeasuredWidth() - an.M(40.0f);
        this.r = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.r) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = ord.v0(null, ord.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                ord.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getMessageReadParticipants;
public final class oj7 extends FrameLayout implements e8c {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final df0 d;
    public final p5b e;
    public final int f;
    public final boolean h;
    public final pt4 n;
    public boolean r;
    public b9c s;
    public int w;

    public oj7(Context context, int i, fi7 fi7Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!fi7Var.s4() && !fi7.d5(fi7Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        pt4 pt4Var = new pt4(context, null);
        this.n = pt4Var;
        pt4Var.e(l8c.A8, l8c.c6, -1);
        pt4Var.setViewType(13);
        pt4Var.setIsSingleCell(false);
        addView(pt4Var, mgf.c(-1.0f, -2));
        p5b p5bVar = new p5b(context);
        this.e = p5bVar;
        p5bVar.setTextSize(16);
        p5bVar.setEllipsizeByGradient(true);
        p5bVar.setRightPadding(cn.M(62.0f));
        addView(p5bVar, mgf.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context, false);
        this.d = df0Var;
        df0Var.setStyle(11);
        df0Var.setAvatarsTextSize(cn.M(22.0f));
        addView(df0Var, mgf.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        n9c.W(p5bVar, l8c.y8, null);
        TLMethod_messages_getMessageReadParticipants tLMethod_messages_getMessageReadParticipants = new TLMethod_messages_getMessageReadParticipants();
        tLMethod_messages_getMessageReadParticipants.msg_id = fi7Var.i1();
        tLMethod_messages_getMessageReadParticipants.peer = pq7.v1(i).m1(fi7.E0(fi7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, mgf.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232313;
        } else {
            i2 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        n9c.x(this, mutate, l8c.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        df0Var.setAlpha(0.0f);
        p5bVar.setAlpha(0.0f);
        TLRPC.Peer peer = fi7Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReadParticipants, new bi(this, j, i, chat));
        int v0 = l8c.v0(null, l8c.C5, false);
        this.w = v0;
        setBackground(l8c.W(v0, 6, 0));
        setEnabled(false);
    }

    public final uo9 a() {
        b9c b9cVar = this.s;
        if (b9cVar != null) {
            return b9cVar;
        }
        b9c b9cVar2 = new b9c(getContext(), null, (byte) 9);
        this.s = b9cVar2;
        getContext();
        b9cVar2.setLayoutManager(new di6());
        this.s.i(new mt(this, (byte) 8));
        this.s.setAdapter(new j01(this, (byte) 5));
        return this.s;
    }

    public final void b() {
        boolean z;
        df0 df0Var;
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
            df0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                df0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                df0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            df0Var.setTranslationX(cn.M(24.0f));
        } else if (arrayList.size() == 2) {
            df0Var.setTranslationX(cn.M(12.0f));
        } else {
            df0Var.setTranslationX(0.0f);
        }
        int M = cn.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        p5b p5bVar = this.e;
        p5bVar.setRightPadding(M);
        df0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            p5bVar.l(j03.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            p5bVar.l(xo6.M0(2131747690, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            p5bVar.l(xo6.G(arrayList2.size(), str, new Object[0]), false);
        }
        p5bVar.animate().alpha(1.0f).setDuration(220L).start();
        df0Var.animate().alpha(1.0f).setDuration(220L).start();
        pt4 pt4Var = this.n;
        pt4Var.animate().alpha(0.0f).setDuration(220L).setListener(new yp4(pt4Var)).start();
        b9c b9cVar = this.s;
        if (b9cVar != null) {
            b9cVar.getAdapter();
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
        pt4 pt4Var = this.n;
        if (pt4Var.getVisibility() != 0) {
            z = false;
        }
        p5b p5bVar = this.e;
        p5bVar.setVisibility(8);
        if (z) {
            pt4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            pt4Var.getLayoutParams().width = getMeasuredWidth();
            pt4Var.setVisibility(0);
        }
        p5bVar.setVisibility(0);
        p5bVar.getLayoutParams().width = getMeasuredWidth() - cn.M(40.0f);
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
            int v0 = l8c.v0(null, l8c.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                l8c.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

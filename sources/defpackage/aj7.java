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
public final class aj7 extends FrameLayout implements w6c {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final df0 d;
    public final q4b e;
    public final int f;
    public final boolean h;
    public final nt4 n;
    public boolean r;
    public t7c s;
    public int w;

    public aj7(Context context, int i, qh7 qh7Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!qh7Var.s4() && !qh7.d5(qh7Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        nt4 nt4Var = new nt4(context, null);
        this.n = nt4Var;
        nt4Var.e(d7c.A8, d7c.c6, -1);
        nt4Var.setViewType(13);
        nt4Var.setIsSingleCell(false);
        addView(nt4Var, eff.c(-1.0f, -2));
        q4b q4bVar = new q4b(context);
        this.e = q4bVar;
        q4bVar.setTextSize(16);
        q4bVar.setEllipsizeByGradient(true);
        q4bVar.setRightPadding(cn.M(62.0f));
        addView(q4bVar, eff.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context, false);
        this.d = df0Var;
        df0Var.setStyle(11);
        df0Var.setAvatarsTextSize(cn.M(22.0f));
        addView(df0Var, eff.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        f8c.W(q4bVar, d7c.y8, null);
        TLMethod_messages_getMessageReadParticipants tLMethod_messages_getMessageReadParticipants = new TLMethod_messages_getMessageReadParticipants();
        tLMethod_messages_getMessageReadParticipants.msg_id = qh7Var.i1();
        tLMethod_messages_getMessageReadParticipants.peer = cq7.w1(i).n1(qh7.E0(qh7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, eff.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232313;
        } else {
            i2 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        f8c.x(this, mutate, d7c.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        df0Var.setAlpha(0.0f);
        q4bVar.setAlpha(0.0f);
        TLRPC.Peer peer = qh7Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReadParticipants, new bi(this, j, i, chat));
        int v0 = d7c.v0(null, d7c.C5, false);
        this.w = v0;
        setBackground(d7c.W(v0, 6, 0));
        setEnabled(false);
    }

    public final un9 a() {
        t7c t7cVar = this.s;
        if (t7cVar != null) {
            return t7cVar;
        }
        t7c t7cVar2 = new t7c(getContext(), null, (byte) 9);
        this.s = t7cVar2;
        getContext();
        t7cVar2.setLayoutManager(new bi6());
        this.s.i(new mt(this, (byte) 8));
        this.s.setAdapter(new i01(this, (byte) 5));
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
        q4b q4bVar = this.e;
        q4bVar.setRightPadding(M);
        df0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            q4bVar.l(h03.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            q4bVar.l(uo6.M0(2131747693, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            q4bVar.l(uo6.G(arrayList2.size(), str, new Object[0]), false);
        }
        q4bVar.animate().alpha(1.0f).setDuration(220L).start();
        df0Var.animate().alpha(1.0f).setDuration(220L).start();
        nt4 nt4Var = this.n;
        nt4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wp4(nt4Var)).start();
        t7c t7cVar = this.s;
        if (t7cVar != null) {
            t7cVar.getAdapter();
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
        nt4 nt4Var = this.n;
        if (nt4Var.getVisibility() != 0) {
            z = false;
        }
        q4b q4bVar = this.e;
        q4bVar.setVisibility(8);
        if (z) {
            nt4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            nt4Var.getLayoutParams().width = getMeasuredWidth();
            nt4Var.setVisibility(0);
        }
        q4bVar.setVisibility(0);
        q4bVar.getLayoutParams().width = getMeasuredWidth() - cn.M(40.0f);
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
            int v0 = d7c.v0(null, d7c.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                d7c.G1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

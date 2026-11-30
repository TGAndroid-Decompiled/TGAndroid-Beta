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
public final class h77 extends FrameLayout implements hqb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final jc0 d;
    public final qoa e;
    public final int f;
    public final boolean h;
    public final pl4 n;
    public boolean r;
    public frb s;
    public int w;

    public h77(Context context, int i, y57 y57Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!y57Var.g4() && !y57.Q4(y57Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        pl4 pl4Var = new pl4(context, null);
        this.n = pl4Var;
        pl4Var.e(pqb.G8, pqb.i6, -1);
        pl4Var.setViewType(13);
        pl4Var.setIsSingleCell(false);
        addView(pl4Var, que.c(-1.0f, -2));
        qoa qoaVar = new qoa(context);
        this.e = qoaVar;
        qoaVar.setTextSize(16);
        qoaVar.setEllipsizeByGradient(true);
        qoaVar.setRightPadding(gl.M(62.0f));
        addView(qoaVar, que.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        jc0 jc0Var = new jc0(context, false);
        this.d = jc0Var;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(jc0Var, que.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        nrb.W(qoaVar, pqb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = y57Var.e1();
        tL_messages_getMessageReadParticipants.peer = ce7.s1(i).j1(y57.B0(y57Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, que.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232306;
        } else {
            i2 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        nrb.x(this, mutate, pqb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        jc0Var.setAlpha(0.0f);
        qoaVar.setAlpha(0.0f);
        TLRPC.Peer peer = y57Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new fg(this, j, i, chat));
        int w0 = pqb.w0(null, pqb.I5, false);
        this.w = w0;
        setBackground(pqb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final l99 a() {
        frb frbVar = this.s;
        if (frbVar != null) {
            return frbVar;
        }
        frb frbVar2 = new frb(getContext(), null, (byte) 9);
        this.s = frbVar2;
        getContext();
        frbVar2.setLayoutManager(new a66());
        this.s.i(new kr(this, (byte) 6));
        this.s.setAdapter(new ox0(this, (byte) 4));
        return this.s;
    }

    public final void b() {
        boolean z;
        jc0 jc0Var;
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
            jc0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                jc0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                jc0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            jc0Var.setTranslationX(gl.M(24.0f));
        } else if (arrayList.size() == 2) {
            jc0Var.setTranslationX(gl.M(12.0f));
        } else {
            jc0Var.setTranslationX(0.0f);
        }
        int M = gl.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        qoa qoaVar = this.e;
        qoaVar.setRightPadding(M);
        jc0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            qoaVar.l(uv2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            qoaVar.l(sc6.M0(2131747847, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            qoaVar.l(sc6.G(arrayList2.size(), str, new Object[0]), false);
        }
        qoaVar.animate().alpha(1.0f).setDuration(220L).start();
        jc0Var.animate().alpha(1.0f).setDuration(220L).start();
        pl4 pl4Var = this.n;
        pl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new dg4(pl4Var)).start();
        frb frbVar = this.s;
        if (frbVar != null) {
            frbVar.getAdapter();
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
        pl4 pl4Var = this.n;
        if (pl4Var.getVisibility() != 0) {
            z = false;
        }
        qoa qoaVar = this.e;
        qoaVar.setVisibility(8);
        if (z) {
            pl4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            pl4Var.getLayoutParams().width = getMeasuredWidth();
            pl4Var.setVisibility(0);
        }
        qoaVar.setVisibility(0);
        qoaVar.getLayoutParams().width = getMeasuredWidth() - gl.M(40.0f);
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
            int w0 = pqb.w0(null, pqb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                pqb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

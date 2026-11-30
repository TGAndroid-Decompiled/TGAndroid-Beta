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
public final class j87 extends FrameLayout implements qrb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final jc0 d;
    public final xpa e;
    public final int f;
    public final boolean h;
    public final ul4 n;
    public boolean r;
    public nsb s;
    public int w;

    public j87(Context context, int i, a77 a77Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!a77Var.g4() && !a77.Q4(a77Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        ul4 ul4Var = new ul4(context, null);
        this.n = ul4Var;
        ul4Var.e(xrb.G8, xrb.i6, -1);
        ul4Var.setViewType(13);
        ul4Var.setIsSingleCell(false);
        addView(ul4Var, rwe.c(-1.0f, -2));
        xpa xpaVar = new xpa(context);
        this.e = xpaVar;
        xpaVar.setTextSize(16);
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.setRightPadding(hl.M(62.0f));
        addView(xpaVar, rwe.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        jc0 jc0Var = new jc0(context, false);
        this.d = jc0Var;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(hl.M(22.0f));
        addView(jc0Var, rwe.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        vsb.W(xpaVar, xrb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = a77Var.e1();
        tL_messages_getMessageReadParticipants.peer = ef7.s1(i).j1(a77.B0(a77Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, rwe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232306;
        } else {
            i2 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        vsb.x(this, mutate, xrb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        jc0Var.setAlpha(0.0f);
        xpaVar.setAlpha(0.0f);
        TLRPC.Peer peer = a77Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new gg(this, j, i, chat));
        int w0 = xrb.w0(null, xrb.I5, false);
        this.w = w0;
        setBackground(xrb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final ra9 a() {
        nsb nsbVar = this.s;
        if (nsbVar != null) {
            return nsbVar;
        }
        nsb nsbVar2 = new nsb(getContext(), null, (byte) 9);
        this.s = nsbVar2;
        getContext();
        nsbVar2.setLayoutManager(new e76());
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
            jc0Var.setTranslationX(hl.M(24.0f));
        } else if (arrayList.size() == 2) {
            jc0Var.setTranslationX(hl.M(12.0f));
        } else {
            jc0Var.setTranslationX(0.0f);
        }
        int M = hl.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        xpa xpaVar = this.e;
        xpaVar.setRightPadding(M);
        jc0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            xpaVar.l(wv2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            xpaVar.l(xd6.M0(2131747847, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            xpaVar.l(xd6.G(arrayList2.size(), str, new Object[0]), false);
        }
        xpaVar.animate().alpha(1.0f).setDuration(220L).start();
        jc0Var.animate().alpha(1.0f).setDuration(220L).start();
        ul4 ul4Var = this.n;
        ul4Var.animate().alpha(0.0f).setDuration(220L).setListener(new jg4(ul4Var)).start();
        nsb nsbVar = this.s;
        if (nsbVar != null) {
            nsbVar.getAdapter();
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
        ul4 ul4Var = this.n;
        if (ul4Var.getVisibility() != 0) {
            z = false;
        }
        xpa xpaVar = this.e;
        xpaVar.setVisibility(8);
        if (z) {
            ul4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            ul4Var.getLayoutParams().width = getMeasuredWidth();
            ul4Var.setVisibility(0);
        }
        xpaVar.setVisibility(0);
        xpaVar.getLayoutParams().width = getMeasuredWidth() - hl.M(40.0f);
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
            int w0 = xrb.w0(null, xrb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                xrb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

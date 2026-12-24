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
public final class pd7 extends FrameLayout implements h0c {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final sd0 d;
    public final xxa e;
    public final int f;
    public final boolean h;
    public final po4 n;
    public boolean r;
    public f1c s;
    public int w;

    public pd7(Context context, int i, fc7 fc7Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!fc7Var.q4() && !fc7.b5(fc7Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        po4 po4Var = new po4(context, null);
        this.n = po4Var;
        po4Var.e(p0c.A8, p0c.c6, -1);
        po4Var.setViewType(13);
        po4Var.setIsSingleCell(false);
        addView(po4Var, o6f.c(-1.0f, -2));
        xxa xxaVar = new xxa(context);
        this.e = xxaVar;
        xxaVar.setTextSize(16);
        xxaVar.setEllipsizeByGradient(true);
        xxaVar.setRightPadding(bm.M(62.0f));
        addView(xxaVar, o6f.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.d = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, o6f.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        r1c.W(xxaVar, p0c.y8, null);
        TLMethod_messages_getMessageReadParticipants tLMethod_messages_getMessageReadParticipants = new TLMethod_messages_getMessageReadParticipants();
        tLMethod_messages_getMessageReadParticipants.msg_id = fc7Var.i1();
        tLMethod_messages_getMessageReadParticipants.peer = pk7.u1(i).l1(fc7.E0(fc7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, o6f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232312;
        } else {
            i2 = 2131232370;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        r1c.x(this, mutate, p0c.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        sd0Var.setAlpha(0.0f);
        xxaVar.setAlpha(0.0f);
        TLRPC.Peer peer = fc7Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReadParticipants, new ah(this, j, i, chat));
        int v0 = p0c.v0(null, p0c.C5, false);
        this.w = v0;
        setBackground(p0c.W(v0, 6, 0));
        setEnabled(false);
    }

    public final bi9 a() {
        f1c f1cVar = this.s;
        if (f1cVar != null) {
            return f1cVar;
        }
        f1c f1cVar2 = new f1c(getContext(), null, (byte) 9);
        this.s = f1cVar2;
        getContext();
        f1cVar2.setLayoutManager(new cc6());
        this.s.i(new ks(this, (byte) 8));
        this.s.setAdapter(new sy0(this, (byte) 5));
        return this.s;
    }

    public final void b() {
        boolean z;
        sd0 sd0Var;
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
            sd0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                sd0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                sd0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            sd0Var.setTranslationX(bm.M(24.0f));
        } else if (arrayList.size() == 2) {
            sd0Var.setTranslationX(bm.M(12.0f));
        } else {
            sd0Var.setTranslationX(0.0f);
        }
        int M = bm.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        xxa xxaVar = this.e;
        xxaVar.setRightPadding(M);
        sd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            xxaVar.l(yx2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            xxaVar.l(wi6.M0(2131747721, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            xxaVar.l(wi6.G(arrayList2.size(), str, new Object[0]), false);
        }
        xxaVar.animate().alpha(1.0f).setDuration(220L).start();
        sd0Var.animate().alpha(1.0f).setDuration(220L).start();
        po4 po4Var = this.n;
        po4Var.animate().alpha(0.0f).setDuration(220L).setListener(new xk4(po4Var)).start();
        f1c f1cVar = this.s;
        if (f1cVar != null) {
            f1cVar.getAdapter();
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
        po4 po4Var = this.n;
        if (po4Var.getVisibility() != 0) {
            z = false;
        }
        xxa xxaVar = this.e;
        xxaVar.setVisibility(8);
        if (z) {
            po4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            po4Var.getLayoutParams().width = getMeasuredWidth();
            po4Var.setVisibility(0);
        }
        xxaVar.setVisibility(0);
        xxaVar.getLayoutParams().width = getMeasuredWidth() - bm.M(40.0f);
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
            int v0 = p0c.v0(null, p0c.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                p0c.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

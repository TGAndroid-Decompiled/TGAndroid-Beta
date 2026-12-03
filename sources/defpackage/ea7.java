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
public final class ea7 extends FrameLayout implements ptb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final hd0 d;
    public final ura e;
    public final int f;
    public final boolean h;
    public final mn4 n;
    public boolean r;
    public mub s;
    public int w;

    public ea7(Context context, int i, u87 u87Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!u87Var.h4() && !u87.R4(u87Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        mn4 mn4Var = new mn4(context, null);
        this.n = mn4Var;
        mn4Var.e(wtb.G8, wtb.i6, -1);
        mn4Var.setViewType(13);
        mn4Var.setIsSingleCell(false);
        addView(mn4Var, sye.c(-1.0f, -2));
        ura uraVar = new ura(context);
        this.e = uraVar;
        uraVar.setTextSize(16);
        uraVar.setEllipsizeByGradient(true);
        uraVar.setRightPadding(pl.M(62.0f));
        addView(uraVar, sye.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        hd0 hd0Var = new hd0(context, false);
        this.d = hd0Var;
        hd0Var.setStyle(11);
        hd0Var.setAvatarsTextSize(pl.M(22.0f));
        addView(hd0Var, sye.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        uub.W(uraVar, wtb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = u87Var.f1();
        tL_messages_getMessageReadParticipants.peer = ah7.s1(i).j1(u87.B0(u87Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, sye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232306;
        } else {
            i2 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        uub.x(this, mutate, wtb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        hd0Var.setAlpha(0.0f);
        uraVar.setAlpha(0.0f);
        TLRPC.Peer peer = u87Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new og(this, j, i, chat));
        int w0 = wtb.w0(null, wtb.I5, false);
        this.w = w0;
        setBackground(wtb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final mc9 a() {
        mub mubVar = this.s;
        if (mubVar != null) {
            return mubVar;
        }
        mub mubVar2 = new mub(getContext(), null, (byte) 9);
        this.s = mubVar2;
        getContext();
        mubVar2.setLayoutManager(new w86());
        this.s.i(new xr(this, (byte) 6));
        this.s.setAdapter(new my0(this, (byte) 4));
        return this.s;
    }

    public final void b() {
        boolean z;
        hd0 hd0Var;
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
            hd0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                hd0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                hd0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            hd0Var.setTranslationX(pl.M(24.0f));
        } else if (arrayList.size() == 2) {
            hd0Var.setTranslationX(pl.M(12.0f));
        } else {
            hd0Var.setTranslationX(0.0f);
        }
        int M = pl.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        ura uraVar = this.e;
        uraVar.setRightPadding(M);
        hd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            uraVar.l(jx2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            uraVar.l(qf6.M0(2131747842, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            uraVar.l(qf6.G(arrayList2.size(), str, new Object[0]), false);
        }
        uraVar.animate().alpha(1.0f).setDuration(220L).start();
        hd0Var.animate().alpha(1.0f).setDuration(220L).start();
        mn4 mn4Var = this.n;
        mn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ai4(mn4Var)).start();
        mub mubVar = this.s;
        if (mubVar != null) {
            mubVar.getAdapter();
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
        mn4 mn4Var = this.n;
        if (mn4Var.getVisibility() != 0) {
            z = false;
        }
        ura uraVar = this.e;
        uraVar.setVisibility(8);
        if (z) {
            mn4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            mn4Var.getLayoutParams().width = getMeasuredWidth();
            mn4Var.setVisibility(0);
        }
        uraVar.setVisibility(0);
        uraVar.getLayoutParams().width = getMeasuredWidth() - pl.M(40.0f);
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
            int w0 = wtb.w0(null, wtb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                wtb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

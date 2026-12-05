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
public final class oa7 extends FrameLayout implements evb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final hd0 d;
    public final gta e;
    public final int f;
    public final boolean h;
    public final vn4 n;
    public boolean r;
    public bwb s;
    public int w;

    public oa7(Context context, int i, e97 e97Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!e97Var.h4() && !e97.R4(e97Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        vn4 vn4Var = new vn4(context, null);
        this.n = vn4Var;
        vn4Var.e(lvb.G8, lvb.i6, -1);
        vn4Var.setViewType(13);
        vn4Var.setIsSingleCell(false);
        addView(vn4Var, j0f.c(-1.0f, -2));
        gta gtaVar = new gta(context);
        this.e = gtaVar;
        gtaVar.setTextSize(16);
        gtaVar.setEllipsizeByGradient(true);
        gtaVar.setRightPadding(pl.M(62.0f));
        addView(gtaVar, j0f.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        hd0 hd0Var = new hd0(context, false);
        this.d = hd0Var;
        hd0Var.setStyle(11);
        hd0Var.setAvatarsTextSize(pl.M(22.0f));
        addView(hd0Var, j0f.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        jwb.W(gtaVar, lvb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = e97Var.f1();
        tL_messages_getMessageReadParticipants.peer = kh7.s1(i).j1(e97.B0(e97Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, j0f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232306;
        } else {
            i2 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        jwb.x(this, mutate, lvb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        hd0Var.setAlpha(0.0f);
        gtaVar.setAlpha(0.0f);
        TLRPC.Peer peer = e97Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new og(this, j, i, chat));
        int w0 = lvb.w0(null, lvb.I5, false);
        this.w = w0;
        setBackground(lvb.Y(w0, 6, 0));
        setEnabled(false);
    }

    public final td9 a() {
        bwb bwbVar = this.s;
        if (bwbVar != null) {
            return bwbVar;
        }
        bwb bwbVar2 = new bwb(getContext(), null, (byte) 9);
        this.s = bwbVar2;
        getContext();
        bwbVar2.setLayoutManager(new g96());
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
        gta gtaVar = this.e;
        gtaVar.setRightPadding(M);
        hd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            gtaVar.l(ix2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            gtaVar.l(ag6.M0(2131747802, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            gtaVar.l(ag6.G(arrayList2.size(), str, new Object[0]), false);
        }
        gtaVar.animate().alpha(1.0f).setDuration(220L).start();
        hd0Var.animate().alpha(1.0f).setDuration(220L).start();
        vn4 vn4Var = this.n;
        vn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ki4(vn4Var)).start();
        bwb bwbVar = this.s;
        if (bwbVar != null) {
            bwbVar.getAdapter();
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
        vn4 vn4Var = this.n;
        if (vn4Var.getVisibility() != 0) {
            z = false;
        }
        gta gtaVar = this.e;
        gtaVar.setVisibility(8);
        if (z) {
            vn4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            vn4Var.getLayoutParams().width = getMeasuredWidth();
            vn4Var.setVisibility(0);
        }
        gtaVar.setVisibility(0);
        gtaVar.getLayoutParams().width = getMeasuredWidth() - pl.M(40.0f);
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
            int w0 = lvb.w0(null, lvb.I5, false);
            if (getBackground() != null && w0 != this.w) {
                this.w = w0;
                lvb.F1(getBackground(), w0, true);
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

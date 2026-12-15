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
public final class mc7 extends FrameLayout implements xxb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final sd0 d;
    public final wva e;
    public final int f;
    public final boolean h;
    public final ro4 n;
    public boolean r;
    public uyb s;
    public int w;

    public mc7(Context context, int i, bb7 bb7Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!bb7Var.i4() && !bb7.T4(bb7Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        ro4 ro4Var = new ro4(context, null);
        this.n = ro4Var;
        ro4Var.e(eyb.A8, eyb.c6, -1);
        ro4Var.setViewType(13);
        ro4Var.setIsSingleCell(false);
        addView(ro4Var, j3f.c(-1.0f, -2));
        wva wvaVar = new wva(context);
        this.e = wvaVar;
        wvaVar.setTextSize(16);
        wvaVar.setEllipsizeByGradient(true);
        wvaVar.setRightPadding(bm.M(62.0f));
        addView(wvaVar, j3f.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.d = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, j3f.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        gzb.W(wvaVar, eyb.y8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = bb7Var.f1();
        tL_messages_getMessageReadParticipants.peer = mj7.s1(i).j1(bb7.B0(bb7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, j3f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232308;
        } else {
            i2 = 2131232366;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        gzb.x(this, mutate, eyb.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        sd0Var.setAlpha(0.0f);
        wvaVar.setAlpha(0.0f);
        TLRPC.Peer peer = bb7Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new ah(this, j, i, chat));
        int v0 = eyb.v0(null, eyb.C5, false);
        this.w = v0;
        setBackground(eyb.V(v0, 6, 0));
        setEnabled(false);
    }

    public final eg9 a() {
        uyb uybVar = this.s;
        if (uybVar != null) {
            return uybVar;
        }
        uyb uybVar2 = new uyb(getContext(), null, (byte) 9);
        this.s = uybVar2;
        getContext();
        uybVar2.setLayoutManager(new ob6());
        this.s.i(new ks(this, (byte) 7));
        this.s.setAdapter(new wy0(this, (byte) 5));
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
        wva wvaVar = this.e;
        wvaVar.setRightPadding(M);
        sd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            wvaVar.l(by2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            wvaVar.l(ii6.M0(2131747770, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            wvaVar.l(ii6.G(arrayList2.size(), str, new Object[0]), false);
        }
        wvaVar.animate().alpha(1.0f).setDuration(220L).start();
        sd0Var.animate().alpha(1.0f).setDuration(220L).start();
        ro4 ro4Var = this.n;
        ro4Var.animate().alpha(0.0f).setDuration(220L).setListener(new gj4(ro4Var)).start();
        uyb uybVar = this.s;
        if (uybVar != null) {
            uybVar.getAdapter();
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
        ro4 ro4Var = this.n;
        if (ro4Var.getVisibility() != 0) {
            z = false;
        }
        wva wvaVar = this.e;
        wvaVar.setVisibility(8);
        if (z) {
            ro4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            ro4Var.getLayoutParams().width = getMeasuredWidth();
            ro4Var.setVisibility(0);
        }
        wvaVar.setVisibility(0);
        wvaVar.getLayoutParams().width = getMeasuredWidth() - bm.M(40.0f);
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
            int v0 = eyb.v0(null, eyb.C5, false);
            if (getBackground() != null && v0 != this.w) {
                this.w = v0;
                eyb.F1(getBackground(), v0, true);
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gka extends e11 {
    public TLRPC.Chat R1;
    public final TLRPC.User S1;
    public final bf T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final xja W1;
    public final aka X1;
    public final fka Y1;
    public final fka Z1;
    public final fka a2;
    public final z71 b2;
    public wde c2;
    public Context d2;

    public gka(Activity activity, TLRPC.Chat chat, TLRPC.User user, bf bfVar, krd krdVar) {
        super(2, krdVar, (Context) activity, true);
        this.D1 = an.M(12.0f);
        this.R0 = true;
        this.R1 = chat;
        this.S1 = user;
        this.U1 = user;
        this.T1 = bfVar;
        mfe.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = an.M(20.0f);
        int i = ord.I5;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, this.K0));
        msd M2 = qsd.M(i);
        frameLayout2.setBackground(Z);
        qsd.j(frameLayout2, Z, M2, null, krdVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232769);
        int i2 = ord.J5;
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, tzg.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.W1 = editTextBoldCursor;
        qsd.X(editTextBoldCursor, ord.L5, krdVar);
        qsd.D(editTextBoldCursor, i2, krdVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(an.M(46.0f), 0, an.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-an.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 25));
        editTextBoldCursor.addTextChangedListener(new zja(this));
        editTextBoldCursor.setHint(qo6.M0(2131745319, null));
        frameLayout2.addView((View) editTextBoldCursor, tzg.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, tzg.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / an.p;
        viewGroup.addView(frameLayout, max, tzg.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.X1 = frameLayout3;
        vg0 vg0Var = new vg0(activity);
        vg0Var.setImageDrawable(new qj9(2131624332, an.M(130.0f), an.M(130.0f)));
        frameLayout3.addView(vg0Var, tzg.e(130, 130, 17));
        fka fkaVar = new fka(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        fkaVar.e.add(new ay9(this, (byte) 29));
        this.Y1 = fkaVar;
        fka fkaVar2 = new fka(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        fkaVar2.e.add(new ay9(this, (byte) 29));
        this.Z1 = fkaVar2;
        fka fkaVar3 = new fka(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        fkaVar3.e.add(new ay9(this, (byte) 29));
        this.a2 = fkaVar3;
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, an.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new ig9(this, (byte) 6));
        bka bkaVar = new bka(this);
        bkaVar.m = false;
        bkaVar.C = false;
        bkaVar.o(d93.h);
        bkaVar.n(350L);
        this.m1.setItemAnimator(bkaVar);
        this.m1.addOnLayoutChangeListener(new cka(this));
        this.m1.l(new dka(this));
        this.b.addView(new eka(this, getContext()), tzg.e(-1, 68, 87));
        z71 z71Var = new z71(krdVar, getContext(), true);
        z71Var.setRoundRadius(24);
        this.b2 = z71Var;
        z71Var.setColor(ord.u0(ord.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / an.p) + 10.0f;
        viewGroup2.addView(z71Var, tzg.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        z71Var.setOnClickListener(new pz8(this, (byte) 27));
        wde wdeVar = this.c2;
        if (wdeVar != null) {
            wdeVar.O(false);
        }
        fkaVar.b();
        fkaVar2.b();
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, false, new hz8(this, (byte) 18), this.K0);
        this.c2 = wdeVar;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131754163, null);
    }

    public final void U0(TLRPC.User user, d4c d4cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        d4c d4cVar2;
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (d4cVar != null && !yg2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                kq7.w1(this.a).R(this.d2, this.R1.id, T, new mv(this, user, d4cVar, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            ?? tLMethod = new TLMethod();
            if (yg2.T(this.R1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tLMethod.channel = tL_inputChannel;
                TLRPC.Chat chat = this.R1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tLMethod.channel = new TLRPC.TL_inputChannelEmpty();
            }
            if (d4cVar != null) {
                d4cVar2 = d4cVar;
            } else {
                d4cVar2 = new TLObject();
            }
            tLMethod.password = d4cVar2;
            tLMethod.user_id = kq7.w1(this.a).u1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new dq0(this, d4cVar, user, twoStepVerificationActivity, (Object) tLMethod, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i;
        int M;
        String str;
        if (yg2.V(this.R1)) {
            i = 2131748642;
        } else {
            i = 2131748633;
        }
        float M2 = an.M(32.0f);
        z71 z71Var = this.b2;
        if (z71Var.getWidth() > 0) {
            M = z71Var.getWidth();
        } else {
            M = an.q.x - an.M(20.0f);
        }
        float max = Math.max(M2, (M - an.M(16.0f)) - z71Var.getTextPaint().measureText(qo6.M0(i, null)));
        TLObject tLObject = this.U1;
        if (tLObject instanceof TLRPC.User) {
            str = zfe.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        z71Var.i(qo6.a0(null, null, i, TextUtils.ellipsize(str, z71Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -an.M(64.0f);
        int i = 0;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i >= oo9Var.getChildCount()) {
                break;
            }
            View childAt = oo9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            z71 z71Var = this.b2;
            if (z71Var != null) {
                z71Var.setColor(ord.u0(ord.l7, this.K0));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}

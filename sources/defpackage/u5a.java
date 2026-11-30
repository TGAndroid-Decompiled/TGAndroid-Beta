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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class u5a extends oy0 {
    public TLRPC.Chat S1;
    public final TLRPC.User T1;
    public final zd U1;
    public TLObject V1;
    public final FrameLayout W1;
    public final m5a X1;
    public final o5a Y1;
    public final t5a Z1;
    public final t5a a2;
    public final t5a b2;
    public final d51 c2;
    public jdc d2;
    public Context e2;

    public u5a(Activity activity, TLRPC.Chat chat, TLRPC.User user, zd zdVar, trb trbVar) {
        super(2, trbVar, (Context) activity, true);
        this.E1 = hl.M(12.0f);
        this.Q0 = true;
        this.S1 = chat;
        this.T1 = user;
        this.V1 = user;
        this.U1 = zdVar;
        wec.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.W1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = hl.M(20.0f);
        int i = xrb.O5;
        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i, this.J0));
        rsb M2 = vsb.M(i);
        frameLayout2.setBackground(b0);
        vsb.j(frameLayout2, b0, M2, null, trbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232756);
        int i2 = xrb.P5;
        vsb.s(imageView, i2, trbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, rwe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.X1 = editTextBoldCursor;
        vsb.X(editTextBoldCursor, xrb.R5, trbVar);
        vsb.D(editTextBoldCursor, i2, trbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(hl.M(46.0f), 0, hl.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-hl.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 23));
        editTextBoldCursor.addTextChangedListener(new n5a(this));
        editTextBoldCursor.setHint(xd6.M0(2131745477, null));
        frameLayout2.addView((View) editTextBoldCursor, rwe.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, rwe.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.o1));
        float f = this.u0 / hl.p;
        viewGroup.addView(frameLayout, max, rwe.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.Y1 = frameLayout3;
        de0 de0Var = new de0(activity);
        de0Var.setImageDrawable(new p59(2131624317, hl.M(130.0f), hl.M(130.0f)));
        frameLayout3.addView(de0Var, rwe.e(130, 130, 17));
        t5a t5aVar = new t5a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        t5aVar.e.add(new q0a(this, (byte) 8));
        this.Z1 = t5aVar;
        t5a t5aVar2 = new t5a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        t5aVar2.e.add(new q0a(this, (byte) 8));
        this.a2 = t5aVar2;
        t5a t5aVar3 = new t5a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        t5aVar3.e.add(new q0a(this, (byte) 8));
        this.b2 = t5aVar3;
        ra9 ra9Var = this.n1;
        int i3 = this.u0;
        ra9Var.setPadding(i3, 0, i3, hl.M(68.0f));
        this.n1.setClipToPadding(false);
        this.n1.setOnItemClickListener(new h79(this, (byte) 4));
        p5a p5aVar = new p5a(this);
        p5aVar.m = false;
        p5aVar.C = false;
        p5aVar.o(v43.h);
        p5aVar.n(350L);
        this.n1.setItemAnimator(p5aVar);
        this.n1.addOnLayoutChangeListener(new q5a(this));
        this.n1.j(new r5a(this));
        this.b.addView(new s5a(this, getContext()), rwe.e(-1, 68, 87));
        d51 d51Var = new d51(trbVar, getContext(), true);
        d51Var.setRoundRadius(24);
        this.c2 = d51Var;
        d51Var.setColor(xrb.v0(xrb.r7, this.J0));
        a1(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.u0 / hl.p) + 10.0f;
        viewGroup2.addView(d51Var, rwe.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        d51Var.setOnClickListener(new cr8(this, (byte) 20));
        jdc jdcVar = this.d2;
        if (jdcVar != null) {
            jdcVar.O(false);
        }
        t5aVar.b();
        t5aVar2.b();
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, false, new wl8(this, (byte) 17), this.J0);
        this.d2 = jdcVar;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131754195, null);
    }

    public final void Z0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.e2 = getContext();
        }
        if (this.e2 != null) {
            if (tL_inputCheckPasswordSRP != null && !gd2.T(this.S1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                ef7.s1(this.a).R(this.e2, this.S1.id, S, new ot(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (gd2.T(this.S1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.S1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
            }
            if (tL_inputCheckPasswordSRP != null) {
                tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
            } else {
                tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_channels_editCreator.password = tL_inputCheckPasswordEmpty;
            tL_channels_editCreator.user_id = ef7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new in0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void a1(boolean z) {
        int i;
        int M;
        String str;
        if (gd2.V(this.S1)) {
            i = 2131748749;
        } else {
            i = 2131748740;
        }
        float M2 = hl.M(32.0f);
        d51 d51Var = this.c2;
        if (d51Var.getWidth() > 0) {
            M = d51Var.getWidth();
        } else {
            M = hl.q.x - hl.M(20.0f);
        }
        float max = Math.max(M2, (M - hl.M(16.0f)) - d51Var.getTextPaint().measureText(xd6.M0(i, null)));
        TLObject tLObject = this.V1;
        if (tLObject instanceof TLRPC.User) {
            str = jfc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        d51Var.i(xd6.a0(null, null, i, TextUtils.ellipsize(str, d51Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void b1() {
        float f = -hl.M(64.0f);
        int i = 0;
        while (true) {
            ra9 ra9Var = this.n1;
            if (i >= ra9Var.getChildCount()) {
                break;
            }
            View childAt = ra9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.W1.setTranslationY(f);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.Z1.a();
        this.a2.a();
        this.b2.a();
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            d51 d51Var = this.c2;
            if (d51Var != null) {
                d51Var.setColor(xrb.v0(xrb.r7, this.J0));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}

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
public final class s9a extends wz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final ae Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final k9a T1;
    public final m9a U1;
    public final r9a V1;
    public final r9a W1;
    public final r9a X1;
    public final l61 Y1;
    public rhc Z1;
    public Context a2;

    public s9a(Activity activity, TLRPC.Chat chat, TLRPC.User user, ae aeVar, ewb ewbVar) {
        super(2, ewbVar, (Context) activity, true);
        this.A1 = am.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = aeVar;
        djc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = am.M(20.0f);
        int i = jwb.O5;
        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i, this.H0));
        dxb M2 = hxb.M(i);
        frameLayout2.setBackground(b0);
        hxb.j(frameLayout2, b0, M2, null, ewbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232764);
        int i2 = jwb.P5;
        hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, b1f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        hxb.X(editTextBoldCursor, jwb.R5, ewbVar);
        hxb.D(editTextBoldCursor, i2, ewbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(am.M(46.0f), 0, am.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-am.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 24));
        editTextBoldCursor.addTextChangedListener(new l9a(this));
        editTextBoldCursor.setHint(jh6.M0(2131745413, null));
        frameLayout2.addView((View) editTextBoldCursor, b1f.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, b1f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / am.p;
        viewGroup.addView(frameLayout, max, b1f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        lf0 lf0Var = new lf0(activity);
        lf0Var.setImageDrawable(new z99(2131624318, am.M(130.0f), am.M(130.0f)));
        frameLayout3.addView(lf0Var, b1f.e(130, 130, 17));
        r9a r9aVar = new r9a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        r9aVar.e.add(new mw9(this, (byte) 20));
        this.V1 = r9aVar;
        r9a r9aVar2 = new r9a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        r9aVar2.e.add(new mw9(this, (byte) 20));
        this.W1 = r9aVar2;
        r9a r9aVar3 = new r9a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        r9aVar3.e.add(new mw9(this, (byte) 20));
        this.X1 = r9aVar3;
        ye9 ye9Var = this.j1;
        int i3 = this.s0;
        ye9Var.setPadding(i3, 0, i3, am.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new cb9(this, (byte) 5));
        n9a n9aVar = new n9a(this);
        n9aVar.m = false;
        n9aVar.C = false;
        n9aVar.o(r63.h);
        n9aVar.n(350L);
        this.j1.setItemAnimator(n9aVar);
        this.j1.addOnLayoutChangeListener(new o9a(this));
        this.j1.j(new p9a(this));
        this.b.addView(new q9a(this, getContext()), b1f.e(-1, 68, 87));
        l61 l61Var = new l61(ewbVar, getContext(), true);
        l61Var.setRoundRadius(24);
        this.Y1 = l61Var;
        l61Var.setColor(jwb.w0(jwb.r7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / am.p) + 10.0f;
        viewGroup2.addView(l61Var, b1f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        l61Var.setOnClickListener(new mt8(this, (byte) 25));
        rhc rhcVar = this.Z1;
        if (rhcVar != null) {
            rhcVar.O(false);
        }
        r9aVar.b();
        r9aVar2.b();
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, false, new cq8(this, (byte) 18), this.H0);
        this.Z1 = rhcVar;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !ve2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                li7.s1(this.a).R(this.a2, this.O1.id, S, new lu(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (ve2.T(this.O1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.O1;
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
            tL_channels_editCreator.user_id = li7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new ro0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i;
        int M;
        String str;
        if (ve2.V(this.O1)) {
            i = 2131748730;
        } else {
            i = 2131748721;
        }
        float M2 = am.M(32.0f);
        l61 l61Var = this.Y1;
        if (l61Var.getWidth() > 0) {
            M = l61Var.getWidth();
        } else {
            M = am.q.x - am.M(20.0f);
        }
        float max = Math.max(M2, (M - am.M(16.0f)) - l61Var.getTextPaint().measureText(jh6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = rjc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        l61Var.i(jh6.a0(null, null, i, TextUtils.ellipsize(str, l61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -am.M(64.0f);
        int i = 0;
        while (true) {
            ye9 ye9Var = this.j1;
            if (i >= ye9Var.getChildCount()) {
                break;
            }
            View childAt = ye9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.S1.setTranslationY(f);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.V1.a();
        this.W1.a();
        this.X1.a();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            l61 l61Var = this.Y1;
            if (l61Var != null) {
                l61Var.setColor(jwb.w0(jwb.r7, this.H0));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}

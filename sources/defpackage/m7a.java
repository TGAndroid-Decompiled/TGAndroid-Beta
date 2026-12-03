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
public final class m7a extends lz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final ge Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final e7a T1;
    public final g7a U1;
    public final l7a V1;
    public final l7a W1;
    public final l7a X1;
    public final a61 Y1;
    public kfc Z1;
    public Context a2;

    public m7a(Activity activity, TLRPC.Chat chat, TLRPC.User user, ge geVar, rtb rtbVar) {
        super(2, rtbVar, (Context) activity, true);
        this.A1 = ol.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = geVar;
        xgc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = ol.M(20.0f);
        int i = wtb.O5;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i, this.H0));
        qub M2 = uub.M(i);
        frameLayout2.setBackground(b0);
        uub.j(frameLayout2, b0, M2, null, rtbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232757);
        int i2 = wtb.P5;
        uub.s(imageView, i2, rtbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, sye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        uub.X(editTextBoldCursor, wtb.R5, rtbVar);
        uub.D(editTextBoldCursor, i2, rtbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(ol.M(46.0f), 0, ol.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-ol.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 23));
        editTextBoldCursor.addTextChangedListener(new f7a(this));
        editTextBoldCursor.setHint(of6.M0(2131745472, null));
        frameLayout2.addView((View) editTextBoldCursor, sye.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, sye.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / ol.p;
        viewGroup.addView(frameLayout, max, sye.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        af0 af0Var = new af0(activity);
        af0Var.setImageDrawable(new k79(2131624317, ol.M(130.0f), ol.M(130.0f)));
        frameLayout3.addView(af0Var, sye.e(130, 130, 17));
        l7a l7aVar = new l7a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        l7aVar.e.add(new e1a(this, (byte) 11));
        this.V1 = l7aVar;
        l7a l7aVar2 = new l7a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        l7aVar2.e.add(new e1a(this, (byte) 11));
        this.W1 = l7aVar2;
        l7a l7aVar3 = new l7a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        l7aVar3.e.add(new e1a(this, (byte) 11));
        this.X1 = l7aVar3;
        lc9 lc9Var = this.j1;
        int i3 = this.s0;
        lc9Var.setPadding(i3, 0, i3, ol.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new c99(this, (byte) 4));
        h7a h7aVar = new h7a(this);
        h7aVar.m = false;
        h7aVar.C = false;
        h7aVar.o(j63.h);
        h7aVar.n(350L);
        this.j1.setItemAnimator(h7aVar);
        this.j1.addOnLayoutChangeListener(new i7a(this));
        this.j1.j(new j7a(this));
        this.b.addView(new k7a(this, getContext()), sye.e(-1, 68, 87));
        a61 a61Var = new a61(rtbVar, getContext(), true);
        a61Var.setRoundRadius(24);
        this.Y1 = a61Var;
        a61Var.setColor(wtb.v0(wtb.r7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / ol.p) + 10.0f;
        viewGroup2.addView(a61Var, sye.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        a61Var.setOnClickListener(new ws8(this, (byte) 20));
        kfc kfcVar = this.Z1;
        if (kfcVar != null) {
            kfcVar.O(false);
        }
        l7aVar.b();
        l7aVar2.b();
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(lc9Var, getContext(), this.a, 0, false, new qn8(this, (byte) 17), this.H0);
        this.Z1 = kfcVar;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !ne2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                yg7.s1(this.a).R(this.a2, this.O1.id, S, new au(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (ne2.T(this.O1)) {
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
            tL_channels_editCreator.user_id = yg7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new fo0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i;
        int M;
        String str;
        if (ne2.V(this.O1)) {
            i = 2131748746;
        } else {
            i = 2131748737;
        }
        float M2 = ol.M(32.0f);
        a61 a61Var = this.Y1;
        if (a61Var.getWidth() > 0) {
            M = a61Var.getWidth();
        } else {
            M = ol.q.x - ol.M(20.0f);
        }
        float max = Math.max(M2, (M - ol.M(16.0f)) - a61Var.getTextPaint().measureText(of6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = lhc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        a61Var.i(of6.a0(null, null, i, TextUtils.ellipsize(str, a61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -ol.M(64.0f);
        int i = 0;
        while (true) {
            lc9 lc9Var = this.j1;
            if (i >= lc9Var.getChildCount()) {
                break;
            }
            View childAt = lc9Var.getChildAt(i);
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
            a61 a61Var = this.Y1;
            if (a61Var != null) {
                a61Var.setColor(wtb.v0(wtb.r7, this.H0));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}

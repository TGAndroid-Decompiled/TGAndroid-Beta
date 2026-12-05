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
public final class u8a extends mz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final he Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final m8a T1;
    public final o8a U1;
    public final t8a V1;
    public final t8a W1;
    public final t8a X1;
    public final b61 Y1;
    public ahc Z1;
    public Context a2;

    public u8a(Activity activity, TLRPC.Chat chat, TLRPC.User user, he heVar, hvb hvbVar) {
        super(2, hvbVar, (Context) activity, true);
        this.A1 = pl.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = heVar;
        nic.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pl.M(20.0f);
        int i = lvb.O5;
        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i, this.H0));
        fwb M2 = jwb.M(i);
        frameLayout2.setBackground(b0);
        jwb.j(frameLayout2, b0, M2, null, hvbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232761);
        int i2 = lvb.P5;
        jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, j0f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        jwb.X(editTextBoldCursor, lvb.R5, hvbVar);
        jwb.D(editTextBoldCursor, i2, hvbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(pl.M(46.0f), 0, pl.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-pl.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 22));
        editTextBoldCursor.addTextChangedListener(new n8a(this));
        editTextBoldCursor.setHint(ag6.M0(2131745429, null));
        frameLayout2.addView((View) editTextBoldCursor, j0f.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, j0f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / pl.p;
        viewGroup.addView(frameLayout, max, j0f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        bf0 bf0Var = new bf0(activity);
        bf0Var.setImageDrawable(new u89(2131624317, pl.M(130.0f), pl.M(130.0f)));
        frameLayout3.addView(bf0Var, j0f.e(130, 130, 17));
        t8a t8aVar = new t8a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        t8aVar.e.add(new ax9(this, (byte) 16));
        this.V1 = t8aVar;
        t8a t8aVar2 = new t8a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        t8aVar2.e.add(new ax9(this, (byte) 16));
        this.W1 = t8aVar2;
        t8a t8aVar3 = new t8a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        t8aVar3.e.add(new ax9(this, (byte) 16));
        this.X1 = t8aVar3;
        td9 td9Var = this.j1;
        int i3 = this.s0;
        td9Var.setPadding(i3, 0, i3, pl.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new la9(this, (byte) 4));
        p8a p8aVar = new p8a(this);
        p8aVar.m = false;
        p8aVar.C = false;
        p8aVar.o(j63.h);
        p8aVar.n(350L);
        this.j1.setItemAnimator(p8aVar);
        this.j1.addOnLayoutChangeListener(new q8a(this));
        this.j1.j(new r8a(this));
        this.b.addView(new s8a(this, getContext()), j0f.e(-1, 68, 87));
        b61 b61Var = new b61(hvbVar, getContext(), true);
        b61Var.setRoundRadius(24);
        this.Y1 = b61Var;
        b61Var.setColor(lvb.v0(lvb.r7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / pl.p) + 10.0f;
        viewGroup2.addView(b61Var, j0f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        b61Var.setOnClickListener(new au8(this, (byte) 21));
        ahc ahcVar = this.Z1;
        if (ahcVar != null) {
            ahcVar.O(false);
        }
        t8aVar.b();
        t8aVar2.b();
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, false, new zo8(this, (byte) 18), this.H0);
        this.Z1 = ahcVar;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131754195, null);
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
                kh7.s1(this.a).R(this.a2, this.O1.id, S, new bu(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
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
            tL_channels_editCreator.user_id = kh7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new go0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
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
        float M2 = pl.M(32.0f);
        b61 b61Var = this.Y1;
        if (b61Var.getWidth() > 0) {
            M = b61Var.getWidth();
        } else {
            M = pl.q.x - pl.M(20.0f);
        }
        float max = Math.max(M2, (M - pl.M(16.0f)) - b61Var.getTextPaint().measureText(ag6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = bjc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        b61Var.i(ag6.a0(null, null, i, TextUtils.ellipsize(str, b61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -pl.M(64.0f);
        int i = 0;
        while (true) {
            td9 td9Var = this.j1;
            if (i >= td9Var.getChildCount()) {
                break;
            }
            View childAt = td9Var.getChildAt(i);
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
            b61 b61Var = this.Y1;
            if (b61Var != null) {
                b61Var.setColor(lvb.v0(lvb.r7, this.H0));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}

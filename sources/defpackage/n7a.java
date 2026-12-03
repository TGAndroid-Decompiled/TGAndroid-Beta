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
public final class n7a extends mz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final he Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final f7a T1;
    public final h7a U1;
    public final m7a V1;
    public final m7a W1;
    public final m7a X1;
    public final b61 Y1;
    public lfc Z1;
    public Context a2;

    public n7a(Activity activity, TLRPC.Chat chat, TLRPC.User user, he heVar, stb stbVar) {
        super(2, stbVar, (Context) activity, true);
        this.A1 = pl.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = heVar;
        ygc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = pl.M(20.0f);
        int i = wtb.O5;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i, this.H0));
        qub M2 = uub.M(i);
        frameLayout2.setBackground(b0);
        uub.j(frameLayout2, b0, M2, null, stbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232757);
        int i2 = wtb.P5;
        uub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, sye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        uub.X(editTextBoldCursor, wtb.R5, stbVar);
        uub.D(editTextBoldCursor, i2, stbVar);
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
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 23));
        editTextBoldCursor.addTextChangedListener(new g7a(this));
        editTextBoldCursor.setHint(qf6.M0(2131745470, null));
        frameLayout2.addView((View) editTextBoldCursor, sye.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, sye.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / pl.p;
        viewGroup.addView(frameLayout, max, sye.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        bf0 bf0Var = new bf0(activity);
        bf0Var.setImageDrawable(new l79(2131624317, pl.M(130.0f), pl.M(130.0f)));
        frameLayout3.addView(bf0Var, sye.e(130, 130, 17));
        m7a m7aVar = new m7a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        m7aVar.e.add(new d1a(this, (byte) 12));
        this.V1 = m7aVar;
        m7a m7aVar2 = new m7a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        m7aVar2.e.add(new d1a(this, (byte) 12));
        this.W1 = m7aVar2;
        m7a m7aVar3 = new m7a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        m7aVar3.e.add(new d1a(this, (byte) 12));
        this.X1 = m7aVar3;
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, pl.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new d99(this, (byte) 4));
        i7a i7aVar = new i7a(this);
        i7aVar.m = false;
        i7aVar.C = false;
        i7aVar.o(k63.h);
        i7aVar.n(350L);
        this.j1.setItemAnimator(i7aVar);
        this.j1.addOnLayoutChangeListener(new j7a(this));
        this.j1.j(new k7a(this));
        this.b.addView(new l7a(this, getContext()), sye.e(-1, 68, 87));
        b61 b61Var = new b61(stbVar, getContext(), true);
        b61Var.setRoundRadius(24);
        this.Y1 = b61Var;
        b61Var.setColor(wtb.v0(wtb.r7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / pl.p) + 10.0f;
        viewGroup2.addView(b61Var, sye.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        b61Var.setOnClickListener(new xs8(this, (byte) 20));
        lfc lfcVar = this.Z1;
        if (lfcVar != null) {
            lfcVar.O(false);
        }
        m7aVar.b();
        m7aVar2.b();
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, false, new rn8(this, (byte) 17), this.H0);
        this.Z1 = lfcVar;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !oe2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                ah7.s1(this.a).R(this.a2, this.O1.id, S, new bu(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (oe2.T(this.O1)) {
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
            tL_channels_editCreator.user_id = ah7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new go0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i;
        int M;
        String str;
        if (oe2.V(this.O1)) {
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
        float max = Math.max(M2, (M - pl.M(16.0f)) - b61Var.getTextPaint().measureText(qf6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = mhc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        b61Var.i(qf6.a0(null, null, i, TextUtils.ellipsize(str, b61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -pl.M(64.0f);
        int i = 0;
        while (true) {
            mc9 mc9Var = this.j1;
            if (i >= mc9Var.getChildCount()) {
                break;
            }
            View childAt = mc9Var.getChildAt(i);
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
                b61Var.setColor(wtb.v0(wtb.r7, this.H0));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}

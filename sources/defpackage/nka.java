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
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class nka extends k11 {
    public TLRPC.Chat R1;
    public final TLRPC.User S1;
    public final cf T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final eka W1;
    public final hka X1;
    public final mka Y1;
    public final mka Z1;
    public final mka a2;
    public final f81 b2;
    public suc c2;
    public Context d2;

    public nka(Activity activity, TLRPC.Chat chat, TLRPC.User user, cf cfVar, h8c h8cVar) {
        super(2, h8cVar, (Context) activity, true);
        this.D1 = cn.M(12.0f);
        this.R0 = true;
        this.R1 = chat;
        this.S1 = user;
        this.U1 = user;
        this.T1 = cfVar;
        hwc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cn.M(20.0f);
        int i = l8c.I5;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i, this.K0));
        j9c M2 = n9c.M(i);
        frameLayout2.setBackground(Z);
        n9c.j(frameLayout2, Z, M2, null, h8cVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232769);
        int i2 = l8c.J5;
        n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, mgf.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.W1 = editTextBoldCursor;
        n9c.X(editTextBoldCursor, l8c.L5, h8cVar);
        n9c.D(editTextBoldCursor, i2, h8cVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(cn.M(46.0f), 0, cn.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-cn.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 25));
        editTextBoldCursor.addTextChangedListener(new gka(this));
        editTextBoldCursor.setHint(xo6.M0(2131745316, null));
        frameLayout2.addView((View) editTextBoldCursor, mgf.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, mgf.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / cn.p;
        viewGroup.addView(frameLayout, max, mgf.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.X1 = frameLayout3;
        yg0 yg0Var = new yg0(activity);
        yg0Var.setImageDrawable(new vj9(2131624332, cn.M(130.0f), cn.M(130.0f)));
        frameLayout3.addView(yg0Var, mgf.e(130, 130, 17));
        mka mkaVar = new mka(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        mkaVar.e.add(new hy9(this, (byte) 29));
        this.Y1 = mkaVar;
        mka mkaVar2 = new mka(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        mkaVar2.e.add(new hy9(this, (byte) 29));
        this.Z1 = mkaVar2;
        mka mkaVar3 = new mka(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        mkaVar3.e.add(new hy9(this, (byte) 29));
        this.a2 = mkaVar3;
        uo9 uo9Var = this.m1;
        int i3 = this.v0;
        uo9Var.setPadding(i3, 0, i3, cn.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new ng9(this, (byte) 6));
        ika ikaVar = new ika(this);
        ikaVar.m = false;
        ikaVar.C = false;
        ikaVar.o(m93.h);
        ikaVar.n(350L);
        this.m1.setItemAnimator(ikaVar);
        this.m1.addOnLayoutChangeListener(new jka(this));
        this.m1.l(new kka(this));
        this.b.addView(new lka(this, getContext()), mgf.e(-1, 68, 87));
        f81 f81Var = new f81(h8cVar, getContext(), true);
        f81Var.setRoundRadius(24);
        this.b2 = f81Var;
        f81Var.setColor(l8c.u0(l8c.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / cn.p) + 10.0f;
        viewGroup2.addView(f81Var, mgf.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        f81Var.setOnClickListener(new h29(this, (byte) 26));
        suc sucVar = this.c2;
        if (sucVar != null) {
            sucVar.O(false);
        }
        mkaVar.b();
        mkaVar2.b();
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, false, new mz8(this, (byte) 18), this.K0);
        this.c2 = sucVar;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131754163, null);
    }

    public final void U0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (tL_inputCheckPasswordSRP != null && !hh2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                pq7.v1(this.a).R(this.d2, this.R1.id, T, new ov(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = new TLMethod_channels_editCreator_layer222();
            if (hh2.T(this.R1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tLMethod_channels_editCreator_layer222.channel = tL_inputChannel;
                TLRPC.Chat chat = this.R1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tLMethod_channels_editCreator_layer222.channel = new TLRPC.TL_inputChannelEmpty();
            }
            if (tL_inputCheckPasswordSRP != null) {
                tL_inputCheckPasswordEmpty = tL_inputCheckPasswordSRP;
            } else {
                tL_inputCheckPasswordEmpty = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tLMethod_channels_editCreator_layer222.password = tL_inputCheckPasswordEmpty;
            tLMethod_channels_editCreator_layer222.user_id = pq7.v1(this.a).t1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_editCreator_layer222, new hq0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tLMethod_channels_editCreator_layer222, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i;
        int M;
        String str;
        if (hh2.V(this.R1)) {
            i = 2131748639;
        } else {
            i = 2131748630;
        }
        float M2 = cn.M(32.0f);
        f81 f81Var = this.b2;
        if (f81Var.getWidth() > 0) {
            M = f81Var.getWidth();
        } else {
            M = cn.q.x - cn.M(20.0f);
        }
        float max = Math.max(M2, (M - cn.M(16.0f)) - f81Var.getTextPaint().measureText(xo6.M0(i, null)));
        TLObject tLObject = this.U1;
        if (tLObject instanceof TLRPC.User) {
            str = uwc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        f81Var.i(xo6.a0(null, null, i, TextUtils.ellipsize(str, f81Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -cn.M(64.0f);
        int i = 0;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i >= uo9Var.getChildCount()) {
                break;
            }
            View childAt = uo9Var.getChildAt(i);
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
    public final void l0() {
        try {
            super.l0();
            f81 f81Var = this.b2;
            if (f81Var != null) {
                f81Var.setColor(l8c.u0(l8c.l7, this.K0));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}

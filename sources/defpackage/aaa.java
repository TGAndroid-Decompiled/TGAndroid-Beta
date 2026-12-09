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
public final class aaa extends wz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final be Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final s9a T1;
    public final u9a U1;
    public final z9a V1;
    public final z9a W1;
    public final z9a X1;
    public final l61 Y1;
    public bic Z1;
    public Context a2;

    public aaa(Activity activity, TLRPC.Chat chat, TLRPC.User user, be beVar, iwb iwbVar) {
        super(2, iwbVar, (Context) activity, true);
        this.A1 = bm.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = beVar;
        njc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = bm.M(20.0f);
        int i = nwb.O5;
        ShapeDrawable b0 = nwb.b0(M, nwb.w0(i, this.H0));
        hxb M2 = lxb.M(i);
        frameLayout2.setBackground(b0);
        lxb.j(frameLayout2, b0, M2, null, iwbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232764);
        int i2 = nwb.P5;
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, k1f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        lxb.X(editTextBoldCursor, nwb.R5, iwbVar);
        lxb.D(editTextBoldCursor, i2, iwbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(bm.M(46.0f), 0, bm.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-bm.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 23));
        editTextBoldCursor.addTextChangedListener(new t9a(this));
        editTextBoldCursor.setHint(kh6.M0(2131745421, null));
        frameLayout2.addView((View) editTextBoldCursor, k1f.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, k1f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / bm.p;
        viewGroup.addView(frameLayout, max, k1f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        lf0 lf0Var = new lf0(activity);
        lf0Var.setImageDrawable(new ia9(2131624318, bm.M(130.0f), bm.M(130.0f)));
        frameLayout3.addView(lf0Var, k1f.e(130, 130, 17));
        z9a z9aVar = new z9a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        z9aVar.e.add(new ku9(this, (byte) 22));
        this.V1 = z9aVar;
        z9a z9aVar2 = new z9a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        z9aVar2.e.add(new ku9(this, (byte) 22));
        this.W1 = z9aVar2;
        z9a z9aVar3 = new z9a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        z9aVar3.e.add(new ku9(this, (byte) 22));
        this.X1 = z9aVar3;
        hf9 hf9Var = this.j1;
        int i3 = this.s0;
        hf9Var.setPadding(i3, 0, i3, bm.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new lb9(this, (byte) 5));
        v9a v9aVar = new v9a(this);
        v9aVar.m = false;
        v9aVar.C = false;
        v9aVar.o(t63.h);
        v9aVar.n(350L);
        this.j1.setItemAnimator(v9aVar);
        this.j1.addOnLayoutChangeListener(new w9a(this));
        this.j1.j(new x9a(this));
        this.b.addView(new y9a(this, getContext()), k1f.e(-1, 68, 87));
        l61 l61Var = new l61(iwbVar, getContext(), true);
        l61Var.setRoundRadius(24);
        this.Y1 = l61Var;
        l61Var.setColor(nwb.w0(nwb.r7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / bm.p) + 10.0f;
        viewGroup2.addView(l61Var, k1f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        l61Var.setOnClickListener(new zt8(this, (byte) 23));
        bic bicVar = this.Z1;
        if (bicVar != null) {
            bicVar.O(false);
        }
        z9aVar.b();
        z9aVar2.b();
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, false, new mq8(this, (byte) 18), this.H0);
        this.Z1 = bicVar;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !we2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                xi7.s1(this.a).R(this.a2, this.O1.id, S, new lu(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (we2.T(this.O1)) {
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
            tL_channels_editCreator.user_id = xi7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new qo0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i;
        int M;
        String str;
        if (we2.V(this.O1)) {
            i = 2131748738;
        } else {
            i = 2131748729;
        }
        float M2 = bm.M(32.0f);
        l61 l61Var = this.Y1;
        if (l61Var.getWidth() > 0) {
            M = l61Var.getWidth();
        } else {
            M = bm.q.x - bm.M(20.0f);
        }
        float max = Math.max(M2, (M - bm.M(16.0f)) - l61Var.getTextPaint().measureText(kh6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = bkc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        l61Var.i(kh6.a0(null, null, i, TextUtils.ellipsize(str, l61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -bm.M(64.0f);
        int i = 0;
        while (true) {
            hf9 hf9Var = this.j1;
            if (i >= hf9Var.getChildCount()) {
                break;
            }
            View childAt = hf9Var.getChildAt(i);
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
                l61Var.setColor(nwb.w0(nwb.r7, this.H0));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}

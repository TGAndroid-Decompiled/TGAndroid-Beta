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
public final class f9a extends rz0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final ne Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final x8a T1;
    public final z8a U1;
    public final e9a V1;
    public final e9a W1;
    public final e9a X1;
    public final g61 Y1;
    public hhc Z1;
    public Context a2;

    public f9a(Activity activity, TLRPC.Chat chat, TLRPC.User user, ne neVar, nvb nvbVar) {
        super(2, nvbVar, (Context) activity, true);
        this.A1 = ul.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = neVar;
        uic.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = ul.M(20.0f);
        int i = svb.O5;
        ShapeDrawable b0 = svb.b0(M, svb.w0(i, this.H0));
        mwb M2 = qwb.M(i);
        frameLayout2.setBackground(b0);
        qwb.j(frameLayout2, b0, M2, null, nvbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232761);
        int i2 = svb.P5;
        qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, n0f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.T1 = editTextBoldCursor;
        qwb.X(editTextBoldCursor, svb.R5, nvbVar);
        qwb.D(editTextBoldCursor, i2, nvbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(ul.M(46.0f), 0, ul.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-ul.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 22));
        editTextBoldCursor.addTextChangedListener(new y8a(this));
        editTextBoldCursor.setHint(fg6.M0(2131745430, null));
        frameLayout2.addView((View) editTextBoldCursor, n0f.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, n0f.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / ul.p;
        viewGroup.addView(frameLayout, max, n0f.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.U1 = frameLayout3;
        gf0 gf0Var = new gf0(activity);
        gf0Var.setImageDrawable(new d99(2131624318, ul.M(130.0f), ul.M(130.0f)));
        frameLayout3.addView(gf0Var, n0f.e(130, 130, 17));
        e9a e9aVar = new e9a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        e9aVar.e.add(new lx9(this, (byte) 16));
        this.V1 = e9aVar;
        e9a e9aVar2 = new e9a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        e9aVar2.e.add(new lx9(this, (byte) 16));
        this.W1 = e9aVar2;
        e9a e9aVar3 = new e9a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        e9aVar3.e.add(new lx9(this, (byte) 16));
        this.X1 = e9aVar3;
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, ul.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new ua9(this, (byte) 4));
        a9a a9aVar = new a9a(this);
        a9aVar.m = false;
        a9aVar.C = false;
        a9aVar.o(n63.h);
        a9aVar.n(350L);
        this.j1.setItemAnimator(a9aVar);
        this.j1.addOnLayoutChangeListener(new b9a(this));
        this.j1.j(new c9a(this));
        this.b.addView(new d9a(this, getContext()), n0f.e(-1, 68, 87));
        g61 g61Var = new g61(nvbVar, getContext(), true);
        g61Var.setRoundRadius(24);
        this.Y1 = g61Var;
        g61Var.setColor(svb.w0(svb.r7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / ul.p) + 10.0f;
        viewGroup2.addView(g61Var, n0f.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        g61Var.setOnClickListener(new gu8(this, (byte) 21));
        hhc hhcVar = this.Z1;
        if (hhcVar != null) {
            hhcVar.O(false);
        }
        e9aVar.b();
        e9aVar2.b();
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, false, new hp8(this, (byte) 18), this.H0);
        this.Z1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !se2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                qh7.s1(this.a).R(this.a2, this.O1.id, S, new gu(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (se2.T(this.O1)) {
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
            tL_channels_editCreator.user_id = qh7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new lo0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i;
        int M;
        String str;
        if (se2.V(this.O1)) {
            i = 2131748747;
        } else {
            i = 2131748738;
        }
        float M2 = ul.M(32.0f);
        g61 g61Var = this.Y1;
        if (g61Var.getWidth() > 0) {
            M = g61Var.getWidth();
        } else {
            M = ul.q.x - ul.M(20.0f);
        }
        float max = Math.max(M2, (M - ul.M(16.0f)) - g61Var.getTextPaint().measureText(fg6.M0(i, null)));
        TLObject tLObject = this.R1;
        if (tLObject instanceof TLRPC.User) {
            str = ijc.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        g61Var.i(fg6.a0(null, null, i, TextUtils.ellipsize(str, g61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -ul.M(64.0f);
        int i = 0;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i >= ce9Var.getChildCount()) {
                break;
            }
            View childAt = ce9Var.getChildAt(i);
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
            g61 g61Var = this.Y1;
            if (g61Var != null) {
                g61Var.setColor(svb.w0(svb.r7, this.H0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}

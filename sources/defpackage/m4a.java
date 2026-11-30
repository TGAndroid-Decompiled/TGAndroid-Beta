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
public final class m4a extends oy0 {
    public TLRPC.Chat S1;
    public final TLRPC.User T1;
    public final yd U1;
    public TLObject V1;
    public final FrameLayout W1;
    public final e4a X1;
    public final g4a Y1;
    public final l4a Z1;
    public final l4a a2;
    public final l4a b2;
    public final d51 c2;
    public ccc d2;
    public Context e2;

    public m4a(Activity activity, TLRPC.Chat chat, TLRPC.User user, yd ydVar, kqb kqbVar) {
        super(2, kqbVar, (Context) activity, true);
        this.E1 = gl.M(12.0f);
        this.Q0 = true;
        this.S1 = chat;
        this.T1 = user;
        this.V1 = user;
        this.U1 = ydVar;
        pdc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.W1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = gl.M(20.0f);
        int i = pqb.O5;
        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i, this.J0));
        jrb M2 = nrb.M(i);
        frameLayout2.setBackground(b0);
        nrb.j(frameLayout2, b0, M2, null, kqbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232756);
        int i2 = pqb.P5;
        nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, que.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        ?? editTextBoldCursor = new EditTextBoldCursor(activity);
        this.X1 = editTextBoldCursor;
        nrb.X(editTextBoldCursor, pqb.R5, kqbVar);
        nrb.D(editTextBoldCursor, i2, kqbVar);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setGravity(112);
        editTextBoldCursor.setClipToPadding(true);
        editTextBoldCursor.setPadding(gl.M(46.0f), 0, gl.M(16.0f), 0);
        editTextBoldCursor.setTranslationY(-gl.M(0.66f));
        editTextBoldCursor.setInputType(editTextBoldCursor.getInputType() | 524288);
        editTextBoldCursor.setImeOptions(33554435);
        editTextBoldCursor.setTextIsSelectable(false);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 23));
        editTextBoldCursor.addTextChangedListener(new f4a(this));
        editTextBoldCursor.setHint(sc6.M0(2131745477, null));
        frameLayout2.addView((View) editTextBoldCursor, que.e(-1, -1, 119));
        frameLayout.addView(frameLayout2, que.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.o1));
        float f = this.u0 / gl.p;
        viewGroup.addView(frameLayout, max, que.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        ?? frameLayout3 = new FrameLayout(activity);
        this.Y1 = frameLayout3;
        de0 de0Var = new de0(activity);
        de0Var.setImageDrawable(new j49(2131624317, gl.M(130.0f), gl.M(130.0f)));
        frameLayout3.addView(de0Var, que.e(130, 130, 17));
        l4a l4aVar = new l4a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        l4aVar.e.add(new jz9(this, (byte) 8));
        this.Z1 = l4aVar;
        l4a l4aVar2 = new l4a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        l4aVar2.e.add(new jz9(this, (byte) 8));
        this.a2 = l4aVar2;
        l4a l4aVar3 = new l4a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        l4aVar3.e.add(new jz9(this, (byte) 8));
        this.b2 = l4aVar3;
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, gl.M(68.0f));
        this.n1.setClipToPadding(false);
        this.n1.setOnItemClickListener(new b69(this, (byte) 4));
        h4a h4aVar = new h4a(this);
        h4aVar.m = false;
        h4aVar.C = false;
        h4aVar.o(t43.h);
        h4aVar.n(350L);
        this.n1.setItemAnimator(h4aVar);
        this.n1.addOnLayoutChangeListener(new i4a(this));
        this.n1.j(new j4a(this));
        this.b.addView(new k4a(this, getContext()), que.e(-1, 68, 87));
        d51 d51Var = new d51(kqbVar, getContext(), true);
        d51Var.setRoundRadius(24);
        this.c2 = d51Var;
        d51Var.setColor(pqb.v0(pqb.r7, this.J0));
        a1(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.u0 / gl.p) + 10.0f;
        viewGroup2.addView(d51Var, que.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        d51Var.setOnClickListener(new up8(this, (byte) 20));
        ccc cccVar = this.d2;
        if (cccVar != null) {
            cccVar.O(false);
        }
        l4aVar.b();
        l4aVar2.b();
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, false, new jl8(this, (byte) 16), this.J0);
        this.d2 = cccVar;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131754195, null);
    }

    public final void Z0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.InputCheckPasswordSRP tL_inputCheckPasswordEmpty;
        if (getContext() != null) {
            this.e2 = getContext();
        }
        if (this.e2 != null) {
            if (tL_inputCheckPasswordSRP != null && !fd2.T(this.S1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                ce7.s1(this.a).R(this.e2, this.S1.id, S, new ot(this, user, tL_inputCheckPasswordSRP, twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (fd2.T(this.S1)) {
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
            tL_channels_editCreator.user_id = ce7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new in0(this, tL_inputCheckPasswordSRP, user, twoStepVerificationActivity, tL_channels_editCreator, (byte) 16));
        }
    }

    public final void a1(boolean z) {
        int i;
        int M;
        String str;
        if (fd2.V(this.S1)) {
            i = 2131748749;
        } else {
            i = 2131748740;
        }
        float M2 = gl.M(32.0f);
        d51 d51Var = this.c2;
        if (d51Var.getWidth() > 0) {
            M = d51Var.getWidth();
        } else {
            M = gl.q.x - gl.M(20.0f);
        }
        float max = Math.max(M2, (M - gl.M(16.0f)) - d51Var.getTextPaint().measureText(sc6.M0(i, null)));
        TLObject tLObject = this.V1;
        if (tLObject instanceof TLRPC.User) {
            str = cec.l((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            str = ((TLRPC.Chat) tLObject).title;
        } else {
            str = "";
        }
        d51Var.i(sc6.a0(null, null, i, TextUtils.ellipsize(str, d51Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void b1() {
        float f = -gl.M(64.0f);
        int i = 0;
        while (true) {
            l99 l99Var = this.n1;
            if (i >= l99Var.getChildCount()) {
                break;
            }
            View childAt = l99Var.getChildAt(i);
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
    public final void p0() {
        try {
            super.p0();
            d51 d51Var = this.c2;
            if (d51Var != null) {
                d51Var.setColor(pqb.v0(pqb.r7, this.J0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}

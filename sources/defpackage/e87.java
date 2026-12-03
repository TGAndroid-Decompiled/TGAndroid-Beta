package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class e87 extends k64 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final c87 F0;
    public t77 G0;
    public t77 H0;
    public t77 I0;
    public t77 J0;
    public t77 K0;
    public t77 L0;
    public t77 M0;
    public t77 N0;
    public final w77 s0;
    public final x77 t0;
    public final ArrayList u0;
    public final p87 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public e87(Context context, PointF pointF, ArrayList arrayList, rm0 rm0Var, boolean z, m10 m10Var) {
        super(context, pointF);
        ax4 ax4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = wtb.I.o();
        this.E0 = new SparseIntArray();
        t18 t18Var = (t18) this;
        this.F0 = new c87(t18Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            u87 u87Var = (u87) arrayList.get(i);
            TLRPC.Message message2 = u87Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = wdb.C(u87Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = u87Var.K1;
                u87 u87Var2 = new u87(i3, message, u87Var.C, ah7.s1(i3).d, ah7.s1(u87Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                u87Var2.M5();
                this.u0.add(u87Var2);
            }
            tL_messageService.id = message2.id;
            tL_messageService.from_id = message2.from_id;
            tL_messageService.peer_id = message2.peer_id;
            tL_messageService.date = message2.date;
            tL_messageService.expire_date = message2.expire_date;
            tL_messageService.action = message2.action;
            tL_messageService.message = message2.message;
            tL_messageService.media = message2.media;
            tL_messageService.flags = message2.flags;
            tL_messageService.flags2 = message2.flags2;
            tL_messageService.rich_message = message2.rich_message;
            tL_messageService.translatedRichMessage = message2.translatedRichMessage;
            tL_messageService.mentioned = message2.mentioned;
            tL_messageService.media_unread = message2.media_unread;
            tL_messageService.out = message2.out;
            tL_messageService.unread = message2.unread;
            tL_messageService.entities = message2.entities;
            tL_messageService.via_bot_name = message2.via_bot_name;
            tL_messageService.reply_markup = message2.reply_markup;
            tL_messageService.views = message2.views;
            tL_messageService.forwards = message2.forwards;
            tL_messageService.replies = message2.replies;
            tL_messageService.edit_date = message2.edit_date;
            tL_messageService.silent = message2.silent;
            tL_messageService.post = message2.post;
            tL_messageService.from_scheduled = message2.from_scheduled;
            tL_messageService.legacy = message2.legacy;
            tL_messageService.edit_hide = message2.edit_hide;
            tL_messageService.pinned = message2.pinned;
            tL_messageService.fwd_from = message2.fwd_from;
            tL_messageService.via_bot_id = message2.via_bot_id;
            tL_messageService.reply_to = message2.reply_to;
            tL_messageService.post_author = message2.post_author;
            tL_messageService.grouped_id = message2.grouped_id;
            tL_messageService.reactions = message2.reactions;
            tL_messageService.restriction_reason = message2.restriction_reason;
            tL_messageService.ttl_period = message2.ttl_period;
            tL_messageService.noforwards = message2.noforwards;
            tL_messageService.invert_media = message2.invert_media;
            tL_messageService.send_state = message2.send_state;
            tL_messageService.fwd_msg_id = message2.fwd_msg_id;
            tL_messageService.attachPath = message2.attachPath;
            tL_messageService.params = message2.params;
            tL_messageService.random_id = message2.random_id;
            tL_messageService.local_id = message2.local_id;
            tL_messageService.dialog_id = message2.dialog_id;
            tL_messageService.ttl = message2.ttl;
            tL_messageService.destroyTime = message2.destroyTime;
            tL_messageService.destroyTimeMillis = message2.destroyTimeMillis;
            tL_messageService.layer = message2.layer;
            tL_messageService.seq_in = message2.seq_in;
            tL_messageService.seq_out = message2.seq_out;
            tL_messageService.with_my_score = message2.with_my_score;
            tL_messageService.replyMessage = message2.replyMessage;
            tL_messageService.reqId = message2.reqId;
            tL_messageService.realId = message2.realId;
            tL_messageService.stickerVerified = message2.stickerVerified;
            tL_messageService.isThreadMessage = message2.isThreadMessage;
            tL_messageService.voiceTranscription = message2.voiceTranscription;
            tL_messageService.voiceTranscriptionOpen = message2.voiceTranscriptionOpen;
            tL_messageService.voiceTranscriptionRated = message2.voiceTranscriptionRated;
            tL_messageService.voiceTranscriptionFinal = message2.voiceTranscriptionFinal;
            tL_messageService.voiceTranscriptionForce = message2.voiceTranscriptionForce;
            tL_messageService.voiceTranscriptionId = message2.voiceTranscriptionId;
            tL_messageService.premiumEffectWasPlayed = message2.premiumEffectWasPlayed;
            tL_messageService.originalLanguage = message2.originalLanguage;
            tL_messageService.translatedToLanguage = message2.translatedToLanguage;
            tL_messageService.translatedText = message2.translatedText;
            tL_messageService.replyStory = message2.replyStory;
            message = tL_messageService;
            C = wdb.C(u87Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = u87Var.K1;
            u87 u87Var22 = new u87(i32, message, u87Var.C, ah7.s1(i32).d, ah7.s1(u87Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            u87Var22.M5();
            this.u0.add(u87Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            p87 p87Var = new p87();
            this.v0 = p87Var;
            p87Var.d.addAll(this.u0);
            p87Var.a = ((u87) this.u0.get(0)).d1();
            p87Var.a();
        }
        w77 w77Var = new w77(t18Var, context);
        this.s0 = w77Var;
        addView(w77Var, sye.c(-1.0f, -1));
        x77 x77Var = new x77(t18Var, context, this.F0);
        this.t0 = x77Var;
        x77Var.setAdapter(new a87(t18Var, context, rm0Var, m10Var, z));
        b87 b87Var = new b87(t18Var, (byte) 0);
        b87Var.O = new bs1(t18Var, (byte) 8);
        x77Var.setLayoutManager(b87Var);
        x77Var.i(new cs1((byte) 8));
        w77Var.addView(x77Var, sye.c(-1.0f, -1));
        if (m10Var != null && m10Var.g) {
            xl3 xl3Var = new xl3(t18Var, (byte) 26);
            ax4 ax4Var2 = new ax4(t18Var, (byte) 18);
            m10Var.b = xl3Var;
            m10Var.c = ax4Var2;
            TextureView textureView = (TextureView) m10Var.a;
            if (textureView != null) {
                xl3Var.a(textureView);
            }
            if (m10Var.d && (ax4Var = (ax4) m10Var.c) != null) {
                ax4Var.a(Integer.valueOf(m10Var.e), Integer.valueOf(m10Var.f));
            }
        }
        k();
    }

    public md2 getCell() {
        x77 x77Var = this.t0;
        if (x77Var != null) {
            for (int i = 0; i < x77Var.getChildCount(); i++) {
                if (x77Var.getChildAt(i) instanceof md2) {
                    return (md2) x77Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    public static md2 q(t18 t18Var) {
        return t18Var.getCell();
    }

    @Override
    public final j64 a() {
        return new d87(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public jb9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new jb9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - pl.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - pl.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + pl.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + pl.M(71.0f));
    }

    @Override
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.x0) {
            s();
        }
    }

    @Override
    public final void onMeasure(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        float y;
        float f;
        float f2;
        float M;
        float f3 = 2.1474836E9f;
        float f4 = -2.1474836E9f;
        int i = 0;
        float f5 = 2.1474836E9f;
        float f6 = -2.1474836E9f;
        while (true) {
            x77 x77Var = this.t0;
            if (i < x77Var.getChildCount()) {
                View childAt = x77Var.getChildAt(i);
                boolean z = childAt instanceof md2;
                w77 w77Var = this.s0;
                if (z) {
                    md2 md2Var = (md2) childAt;
                    if (md2Var.getMessageObject() != null && md2Var.getMessageObject().h4() && md2Var.getPhotoImage() != null) {
                        f = md2Var.getX() + w77Var.getX() + md2Var.getPhotoImage().L0;
                        f2 = md2Var.getPhotoImage().w() + md2Var.getX() + w77Var.getX();
                        M = md2Var.getY() + w77Var.getY() + md2Var.getPhotoImage().M0;
                        y = md2Var.getPhotoImage().x() + md2Var.getY() + w77Var.getY();
                    } else {
                        float x = childAt.getX() + w77Var.getX() + md2Var.getBackgroundDrawableLeft() + pl.M(1.0f);
                        if (this.v0 == null) {
                            x += pl.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + w77Var.getX()) + md2Var.getBackgroundDrawableRight()) - pl.M(1.66f);
                        float y2 = childAt.getY() + w77Var.getY() + md2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + w77Var.getY()) + md2Var.getBackgroundDrawableBottom()) - pl.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = pl.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof fm1) {
                    fm1 fm1Var = (fm1) childAt;
                    if (fm1Var.U()) {
                        float x3 = fm1Var.getX() + w77Var.getX() + fm1Var.getBoundsLeft();
                        float x4 = fm1Var.getX() + w77Var.getX() + fm1Var.getBoundsRight();
                        float y3 = fm1Var.getY() + w77Var.getY();
                        float y4 = fm1Var.getY() + w77Var.getY() + fm1Var.getMeasuredHeight();
                        f3 = Math.min(Math.min(f3, x3), x4);
                        f6 = Math.max(Math.max(f6, x3), x4);
                        f5 = Math.min(Math.min(f5, y3), y4);
                        f4 = Math.max(Math.max(f4, y3), y4);
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return pl.M(mka.T0);
            }
        }
    }

    public final void s() {
        x77 x77Var = this.t0;
        x77Var.invalidate();
        for (int i = 0; i < x77Var.getChildCount(); i++) {
            x77Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.wdb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.setupTheme(wdb):void");
    }
}

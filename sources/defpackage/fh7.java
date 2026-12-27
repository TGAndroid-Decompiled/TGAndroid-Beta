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
public abstract class fh7 extends db4 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final dh7 I0;
    public vg7 J0;
    public vg7 K0;
    public vg7 L0;
    public vg7 M0;
    public vg7 N0;
    public vg7 O0;
    public vg7 P0;
    public vg7 Q0;
    public final yg7 v0;
    public final zg7 w0;
    public final ArrayList x0;
    public final qh7 y0;
    public boolean z0;

    public fh7(Context context, PointF pointF, ArrayList arrayList, po0 po0Var, boolean z, e30 e30Var) {
        super(context, pointF);
        j35 j35Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.x0 = new ArrayList();
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = ord.I.o();
        this.H0 = new SparseIntArray();
        kd8 kd8Var = (kd8) this;
        this.I0 = new dh7(kd8Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            vh7 vh7Var = (vh7) arrayList.get(i);
            TLRPC.Message message2 = vh7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = urb.C(vh7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = vh7Var.K1;
                vh7 vh7Var2 = new vh7(i3, message, vh7Var.C, kq7.w1(i3).d, kq7.w1(vh7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                vh7Var2.Z5();
                this.x0.add(vh7Var2);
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
            C = urb.C(vh7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = vh7Var.K1;
            vh7 vh7Var22 = new vh7(i32, message, vh7Var.C, kq7.w1(i32).d, kq7.w1(vh7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            vh7Var22.Z5();
            this.x0.add(vh7Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            qh7 qh7Var = new qh7();
            this.y0 = qh7Var;
            qh7Var.d.addAll(this.x0);
            qh7Var.a = ((vh7) this.x0.get(0)).g1();
            qh7Var.a();
        }
        yg7 yg7Var = new yg7(kd8Var, context);
        this.v0 = yg7Var;
        addView(yg7Var, tzg.c(-1.0f, -1));
        zg7 zg7Var = new zg7(kd8Var, context, this.I0);
        this.w0 = zg7Var;
        zg7Var.setAdapter(new bh7(kd8Var, context, po0Var, e30Var, z));
        ch7 ch7Var = new ch7(kd8Var, (byte) 0);
        ch7Var.O = new rt0(kd8Var, (byte) 9);
        zg7Var.setLayoutManager(ch7Var);
        zg7Var.i(new rm3((byte) 7));
        yg7Var.addView(zg7Var, tzg.c(-1.0f, -1));
        if (e30Var != null && e30Var.g) {
            eq3 eq3Var = new eq3(kd8Var, (byte) 28);
            j35 j35Var2 = new j35(kd8Var, (byte) 18);
            e30Var.b = eq3Var;
            e30Var.c = j35Var2;
            TextureView textureView = (TextureView) e30Var.a;
            if (textureView != null) {
                eq3Var.a(textureView);
            }
            if (e30Var.d && (j35Var = (j35) e30Var.c) != null) {
                j35Var.a(Integer.valueOf(e30Var.e), Integer.valueOf(e30Var.f));
            }
        }
        k();
    }

    public wf2 getCell() {
        zg7 zg7Var = this.w0;
        if (zg7Var != null) {
            for (int i = 0; i < zg7Var.getChildCount(); i++) {
                if (zg7Var.getChildAt(i) instanceof wf2) {
                    return (wf2) zg7Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final cb4 a() {
        return new eh7(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public mn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new mn9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - an.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - an.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + an.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + an.M(71.0f));
    }

    @Override
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.A0) {
            s();
        }
    }

    @Override
    public final void onMeasure(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh7.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        ieb iebVar;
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
            zg7 zg7Var = this.w0;
            if (i < zg7Var.getChildCount()) {
                View childAt = zg7Var.getChildAt(i);
                boolean z = childAt instanceof wf2;
                yg7 yg7Var = this.v0;
                if (z) {
                    wf2 wf2Var = (wf2) childAt;
                    if (wf2Var.getMessageObject() != null && wf2Var.getMessageObject().s4() && wf2Var.getPhotoImage() != null) {
                        f = wf2Var.getX() + yg7Var.getX() + wf2Var.getPhotoImage().O0;
                        f2 = wf2Var.getPhotoImage().v() + wf2Var.getX() + yg7Var.getX();
                        M = wf2Var.getY() + yg7Var.getY() + wf2Var.getPhotoImage().P0;
                        y = wf2Var.getPhotoImage().w() + wf2Var.getY() + yg7Var.getY();
                    } else {
                        float x = childAt.getX() + yg7Var.getX() + wf2Var.getBackgroundDrawableLeft() + an.M(1.0f);
                        if (this.y0 == null) {
                            x += an.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + yg7Var.getX()) + wf2Var.getBackgroundDrawableRight()) - an.M(1.66f);
                        float y2 = childAt.getY() + yg7Var.getY() + wf2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + yg7Var.getY()) + wf2Var.getBackgroundDrawableBottom()) - an.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = an.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof zn1) {
                    zn1 zn1Var = (zn1) childAt;
                    if (zn1Var instanceof gj2) {
                        gj2 gj2Var = (gj2) zn1Var;
                        if (gj2Var.B0 != null && (iebVar = gj2Var.H0) != null && iebVar.Q != null) {
                            float x3 = zn1Var.getX() + yg7Var.getX() + zn1Var.getBoundsLeft();
                            float x4 = zn1Var.getX() + yg7Var.getX() + zn1Var.getBoundsRight();
                            float y3 = zn1Var.getY() + yg7Var.getY();
                            float y4 = zn1Var.getY() + yg7Var.getY() + zn1Var.getMeasuredHeight();
                            f3 = Math.min(Math.min(f3, x3), x4);
                            f6 = Math.max(Math.max(f6, x3), x4);
                            f5 = Math.min(Math.min(f5, y3), y4);
                            f4 = Math.max(Math.max(f4, y3), y4);
                        }
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return an.M(pxa.U0);
            }
        }
    }

    public final void s() {
        zg7 zg7Var = this.w0;
        zg7Var.invalidate();
        for (int i = 0; i < zg7Var.getChildCount(); i++) {
            zg7Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.urb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh7.setupTheme(urb):void");
    }
}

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
public abstract class k67 extends t44 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final i67 F0;
    public a67 G0;
    public a67 H0;
    public a67 I0;
    public a67 J0;
    public a67 K0;
    public a67 L0;
    public a67 M0;
    public a67 N0;
    public final c67 s0;
    public final d67 t0;
    public final ArrayList u0;
    public final v67 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public k67(Context context, PointF pointF, ArrayList arrayList, tl0 tl0Var, boolean z, n00 n00Var) {
        super(context, pointF);
        iv4 iv4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = xrb.I.o();
        this.E0 = new SparseIntArray();
        yz7 yz7Var = (yz7) this;
        this.F0 = new i67(yz7Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            a77 a77Var = (a77) arrayList.get(i);
            TLRPC.Message message2 = a77Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = zbb.C(a77Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = a77Var.K1;
                a77 a77Var2 = new a77(i3, message, a77Var.C, ef7.s1(i3).d, ef7.s1(a77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                a77Var2.K5();
                this.u0.add(a77Var2);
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
            C = zbb.C(a77Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = a77Var.K1;
            a77 a77Var22 = new a77(i32, message, a77Var.C, ef7.s1(i32).d, ef7.s1(a77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            a77Var22.K5();
            this.u0.add(a77Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            v67 v67Var = new v67();
            this.v0 = v67Var;
            v67Var.d.addAll(this.u0);
            v67Var.a = ((a77) this.u0.get(0)).c1();
            v67Var.a();
        }
        c67 c67Var = new c67(yz7Var, context);
        this.s0 = c67Var;
        addView(c67Var, rwe.c(-1.0f, -1));
        d67 d67Var = new d67(yz7Var, context, this.F0);
        this.t0 = d67Var;
        d67Var.setAdapter(new g67(yz7Var, context, tl0Var, n00Var, z));
        h67 h67Var = new h67(yz7Var, (byte) 0);
        h67Var.O = new cr1(yz7Var, (byte) 8);
        d67Var.setLayoutManager(h67Var);
        d67Var.i(new dr1((byte) 8));
        c67Var.addView(d67Var, rwe.c(-1.0f, -1));
        if (n00Var != null && n00Var.g) {
            lk3 lk3Var = new lk3(yz7Var, (byte) 26);
            iv4 iv4Var2 = new iv4(yz7Var, (byte) 18);
            n00Var.b = lk3Var;
            n00Var.c = iv4Var2;
            TextureView textureView = (TextureView) n00Var.a;
            if (textureView != null) {
                lk3Var.a(textureView);
            }
            if (n00Var.d && (iv4Var = (iv4) n00Var.c) != null) {
                iv4Var.a(Integer.valueOf(n00Var.e), Integer.valueOf(n00Var.f));
            }
        }
        k();
    }

    public fc2 getCell() {
        d67 d67Var = this.t0;
        if (d67Var != null) {
            for (int i = 0; i < d67Var.getChildCount(); i++) {
                if (d67Var.getChildAt(i) instanceof fc2) {
                    return (fc2) d67Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    public static fc2 q(yz7 yz7Var) {
        return yz7Var.getCell();
    }

    @Override
    public final s44 a() {
        return new j67(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public o99 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new o99(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - hl.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - hl.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + hl.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + hl.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k67.onMeasure(int, int):void");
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
            d67 d67Var = this.t0;
            if (i < d67Var.getChildCount()) {
                View childAt = d67Var.getChildAt(i);
                boolean z = childAt instanceof fc2;
                c67 c67Var = this.s0;
                if (z) {
                    fc2 fc2Var = (fc2) childAt;
                    if (fc2Var.getMessageObject() != null && fc2Var.getMessageObject().g4() && fc2Var.getPhotoImage() != null) {
                        f = fc2Var.getX() + c67Var.getX() + fc2Var.getPhotoImage().L0;
                        f2 = fc2Var.getPhotoImage().w() + fc2Var.getX() + c67Var.getX();
                        M = fc2Var.getY() + c67Var.getY() + fc2Var.getPhotoImage().M0;
                        y = fc2Var.getPhotoImage().x() + fc2Var.getY() + c67Var.getY();
                    } else {
                        float x = childAt.getX() + c67Var.getX() + fc2Var.getBackgroundDrawableLeft() + hl.M(1.0f);
                        if (this.v0 == null) {
                            x += hl.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + c67Var.getX()) + fc2Var.getBackgroundDrawableRight()) - hl.M(1.66f);
                        float y2 = childAt.getY() + c67Var.getY() + fc2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + c67Var.getY()) + fc2Var.getBackgroundDrawableBottom()) - hl.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = hl.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    if (fl1Var.T()) {
                        float x3 = fl1Var.getX() + c67Var.getX() + fl1Var.getBoundsLeft();
                        float x4 = fl1Var.getX() + c67Var.getX() + fl1Var.getBoundsRight();
                        float y3 = fl1Var.getY() + c67Var.getY();
                        float y4 = fl1Var.getY() + c67Var.getY() + fl1Var.getMeasuredHeight();
                        f3 = Math.min(Math.min(f3, x3), x4);
                        f6 = Math.max(Math.max(f6, x3), x4);
                        f5 = Math.min(Math.min(f5, y3), y4);
                        f4 = Math.max(Math.max(f4, y3), y4);
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return hl.M(qia.U0);
            }
        }
    }

    public final void s() {
        d67 d67Var = this.t0;
        d67Var.invalidate();
        for (int i = 0; i < d67Var.getChildCount(); i++) {
            d67Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.zbb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k67.setupTheme(zbb):void");
    }
}

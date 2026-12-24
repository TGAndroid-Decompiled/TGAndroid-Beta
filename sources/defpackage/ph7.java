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
public abstract class ph7 extends jb4 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final nh7 I0;
    public fh7 J0;
    public fh7 K0;
    public fh7 L0;
    public fh7 M0;
    public fh7 N0;
    public fh7 O0;
    public fh7 P0;
    public fh7 Q0;
    public final ih7 v0;
    public final jh7 w0;
    public final ArrayList x0;
    public final ai7 y0;
    public boolean z0;

    public ph7(Context context, PointF pointF, ArrayList arrayList, to0 to0Var, boolean z, g30 g30Var) {
        super(context, pointF);
        o35 o35Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.x0 = new ArrayList();
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = l8c.I.o();
        this.H0 = new SparseIntArray();
        pd8 pd8Var = (pd8) this;
        this.I0 = new nh7(pd8Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            fi7 fi7Var = (fi7) arrayList.get(i);
            TLRPC.Message message2 = fi7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = bsb.C(fi7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = fi7Var.K1;
                fi7 fi7Var2 = new fi7(i3, message, fi7Var.C, pq7.v1(i3).d, pq7.v1(fi7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                fi7Var2.Z5();
                this.x0.add(fi7Var2);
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
            C = bsb.C(fi7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = fi7Var.K1;
            fi7 fi7Var22 = new fi7(i32, message, fi7Var.C, pq7.v1(i32).d, pq7.v1(fi7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            fi7Var22.Z5();
            this.x0.add(fi7Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            ai7 ai7Var = new ai7();
            this.y0 = ai7Var;
            ai7Var.d.addAll(this.x0);
            ai7Var.a = ((fi7) this.x0.get(0)).g1();
            ai7Var.a();
        }
        ih7 ih7Var = new ih7(pd8Var, context);
        this.v0 = ih7Var;
        addView(ih7Var, mgf.c(-1.0f, -1));
        jh7 jh7Var = new jh7(pd8Var, context, this.I0);
        this.w0 = jh7Var;
        jh7Var.setAdapter(new lh7(pd8Var, context, to0Var, g30Var, z));
        mh7 mh7Var = new mh7(pd8Var, (byte) 0);
        mh7Var.O = new wt0(pd8Var, (byte) 9);
        jh7Var.setLayoutManager(mh7Var);
        jh7Var.i(new ym3((byte) 7));
        ih7Var.addView(jh7Var, mgf.c(-1.0f, -1));
        if (g30Var != null && g30Var.g) {
            lq3 lq3Var = new lq3(pd8Var, (byte) 27);
            o35 o35Var2 = new o35(pd8Var, (byte) 18);
            g30Var.b = lq3Var;
            g30Var.c = o35Var2;
            TextureView textureView = (TextureView) g30Var.a;
            if (textureView != null) {
                lq3Var.a(textureView);
            }
            if (g30Var.d && (o35Var = (o35) g30Var.c) != null) {
                o35Var.a(Integer.valueOf(g30Var.e), Integer.valueOf(g30Var.f));
            }
        }
        k();
    }

    public eg2 getCell() {
        jh7 jh7Var = this.w0;
        if (jh7Var != null) {
            for (int i = 0; i < jh7Var.getChildCount(); i++) {
                if (jh7Var.getChildAt(i) instanceof eg2) {
                    return (eg2) jh7Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final ib4 a() {
        return new oh7(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public sn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new sn9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - cn.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - cn.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + cn.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + cn.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph7.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        oeb oebVar;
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
            jh7 jh7Var = this.w0;
            if (i < jh7Var.getChildCount()) {
                View childAt = jh7Var.getChildAt(i);
                boolean z = childAt instanceof eg2;
                ih7 ih7Var = this.v0;
                if (z) {
                    eg2 eg2Var = (eg2) childAt;
                    if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().s4() && eg2Var.getPhotoImage() != null) {
                        f = eg2Var.getX() + ih7Var.getX() + eg2Var.getPhotoImage().O0;
                        f2 = eg2Var.getPhotoImage().v() + eg2Var.getX() + ih7Var.getX();
                        M = eg2Var.getY() + ih7Var.getY() + eg2Var.getPhotoImage().P0;
                        y = eg2Var.getPhotoImage().w() + eg2Var.getY() + ih7Var.getY();
                    } else {
                        float x = childAt.getX() + ih7Var.getX() + eg2Var.getBackgroundDrawableLeft() + cn.M(1.0f);
                        if (this.y0 == null) {
                            x += cn.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + ih7Var.getX()) + eg2Var.getBackgroundDrawableRight()) - cn.M(1.66f);
                        float y2 = childAt.getY() + ih7Var.getY() + eg2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + ih7Var.getY()) + eg2Var.getBackgroundDrawableBottom()) - cn.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = cn.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof fo1) {
                    fo1 fo1Var = (fo1) childAt;
                    if (fo1Var instanceof pj2) {
                        pj2 pj2Var = (pj2) fo1Var;
                        if (pj2Var.B0 != null && (oebVar = pj2Var.H0) != null && oebVar.Q != null) {
                            float x3 = fo1Var.getX() + ih7Var.getX() + fo1Var.getBoundsLeft();
                            float x4 = fo1Var.getX() + ih7Var.getX() + fo1Var.getBoundsRight();
                            float y3 = fo1Var.getY() + ih7Var.getY();
                            float y4 = fo1Var.getY() + ih7Var.getY() + fo1Var.getMeasuredHeight();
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
                return cn.M(yxa.U0);
            }
        }
    }

    public final void s() {
        jh7 jh7Var = this.w0;
        jh7Var.invalidate();
        for (int i = 0; i < jh7Var.getChildCount(); i++) {
            jh7Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.bsb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph7.setupTheme(bsb):void");
    }
}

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
public abstract class c67 extends m54 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final a67 F0;
    public s57 G0;
    public s57 H0;
    public s57 I0;
    public s57 J0;
    public s57 K0;
    public s57 L0;
    public s57 M0;
    public s57 N0;
    public final u57 s0;
    public final v57 t0;
    public final ArrayList u0;
    public final n67 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public c67(Context context, PointF pointF, ArrayList arrayList, tm0 tm0Var, boolean z, n10 n10Var) {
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
        this.D0 = brb.I.o();
        this.E0 = new SparseIntArray();
        cz7 cz7Var = (cz7) this;
        this.F0 = new a67(cz7Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            s67 s67Var = (s67) arrayList.get(i);
            TLRPC.Message message2 = s67Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = zab.C(s67Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = s67Var.K1;
                s67 s67Var2 = new s67(i3, message, s67Var.C, ye7.t1(i3).d, ye7.t1(s67Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                s67Var2.K5();
                this.u0.add(s67Var2);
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
            C = zab.C(s67Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = s67Var.K1;
            s67 s67Var22 = new s67(i32, message, s67Var.C, ye7.t1(i32).d, ye7.t1(s67Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            s67Var22.K5();
            this.u0.add(s67Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            n67 n67Var = new n67();
            this.v0 = n67Var;
            n67Var.d.addAll(this.u0);
            n67Var.a = ((s67) this.u0.get(0)).c1();
            n67Var.a();
        }
        u57 u57Var = new u57(cz7Var, context);
        this.s0 = u57Var;
        addView(u57Var, dve.c(-1.0f, -1));
        v57 v57Var = new v57(cz7Var, context, this.F0);
        this.t0 = v57Var;
        v57Var.setAdapter(new y57(cz7Var, context, tm0Var, n10Var, z));
        z57 z57Var = new z57(cz7Var, (byte) 0);
        z57Var.O = new as1(cz7Var, (byte) 8);
        v57Var.setLayoutManager(z57Var);
        v57Var.i(new bs1((byte) 8));
        u57Var.addView(v57Var, dve.c(-1.0f, -1));
        if (n10Var != null && n10Var.g) {
            gl3 gl3Var = new gl3(cz7Var, (byte) 26);
            iv4 iv4Var2 = new iv4(cz7Var, (byte) 17);
            n10Var.b = gl3Var;
            n10Var.c = iv4Var2;
            TextureView textureView = (TextureView) n10Var.a;
            if (textureView != null) {
                gl3Var.a(textureView);
            }
            if (n10Var.d && (iv4Var = (iv4) n10Var.c) != null) {
                iv4Var.a(Integer.valueOf(n10Var.e), Integer.valueOf(n10Var.f));
            }
        }
        k();
    }

    public bd2 getCell() {
        v57 v57Var = this.t0;
        if (v57Var != null) {
            for (int i = 0; i < v57Var.getChildCount(); i++) {
                if (v57Var.getChildAt(i) instanceof bd2) {
                    return (bd2) v57Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    public static bd2 q(cz7 cz7Var) {
        return cz7Var.getCell();
    }

    @Override
    public final l54 a() {
        return new b67(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public p89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new p89(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - hm.L(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - hm.L(35.5f), (getScale() * getMeasuredWidth() * scaleX) + hm.L(71.0f), (getScale() * getMeasuredHeight() * scaleX) + hm.L(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c67.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        float y;
        float f;
        float f2;
        float L;
        float f3 = 2.1474836E9f;
        float f4 = -2.1474836E9f;
        int i = 0;
        float f5 = 2.1474836E9f;
        float f6 = -2.1474836E9f;
        while (true) {
            v57 v57Var = this.t0;
            if (i < v57Var.getChildCount()) {
                View childAt = v57Var.getChildAt(i);
                boolean z = childAt instanceof bd2;
                u57 u57Var = this.s0;
                if (z) {
                    bd2 bd2Var = (bd2) childAt;
                    if (bd2Var.getMessageObject() != null && bd2Var.getMessageObject().g4() && bd2Var.getPhotoImage() != null) {
                        f = bd2Var.getX() + u57Var.getX() + bd2Var.getPhotoImage().L0;
                        f2 = bd2Var.getPhotoImage().w() + bd2Var.getX() + u57Var.getX();
                        L = bd2Var.getY() + u57Var.getY() + bd2Var.getPhotoImage().M0;
                        y = bd2Var.getPhotoImage().x() + bd2Var.getY() + u57Var.getY();
                    } else {
                        float x = childAt.getX() + u57Var.getX() + bd2Var.getBackgroundDrawableLeft() + hm.L(1.0f);
                        if (this.v0 == null) {
                            x += hm.L(8.0f);
                        }
                        float x2 = ((childAt.getX() + u57Var.getX()) + bd2Var.getBackgroundDrawableRight()) - hm.L(1.66f);
                        float y2 = childAt.getY() + u57Var.getY() + bd2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + u57Var.getY()) + bd2Var.getBackgroundDrawableBottom()) - hm.L(1.0f);
                        f = x;
                        f2 = x2;
                        L = hm.L(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, L), y);
                    f4 = Math.max(Math.max(f4, L), y);
                } else if (childAt instanceof dm1) {
                    dm1 dm1Var = (dm1) childAt;
                    if (dm1Var.T()) {
                        float x3 = dm1Var.getX() + u57Var.getX() + dm1Var.getBoundsLeft();
                        float x4 = dm1Var.getX() + u57Var.getX() + dm1Var.getBoundsRight();
                        float y3 = dm1Var.getY() + u57Var.getY();
                        float y4 = dm1Var.getY() + u57Var.getY() + dm1Var.getMeasuredHeight();
                        f3 = Math.min(Math.min(f3, x3), x4);
                        f6 = Math.max(Math.max(f6, x3), x4);
                        f5 = Math.min(Math.min(f5, y3), y4);
                        f4 = Math.max(Math.max(f4, y3), y4);
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return hm.L(rha.U0);
            }
        }
    }

    public final void s() {
        v57 v57Var = this.t0;
        v57Var.invalidate();
        for (int i = 0; i < v57Var.getChildCount(); i++) {
            v57Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.zab r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c67.setupTheme(zab):void");
    }
}

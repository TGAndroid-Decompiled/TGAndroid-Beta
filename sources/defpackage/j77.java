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
public abstract class j77 extends o54 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final h77 F0;
    public y67 G0;
    public y67 H0;
    public y67 I0;
    public y67 J0;
    public y67 K0;
    public y67 L0;
    public y67 M0;
    public y67 N0;
    public final b77 s0;
    public final c77 t0;
    public final ArrayList u0;
    public final u77 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public j77(Context context, PointF pointF, ArrayList arrayList, em0 em0Var, boolean z, y00 y00Var) {
        super(context, pointF);
        ew4 ew4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = zsb.I.o();
        this.E0 = new SparseIntArray();
        z08 z08Var = (z08) this;
        this.F0 = new h77(z08Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            z77 z77Var = (z77) arrayList.get(i);
            TLRPC.Message message2 = z77Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = zcb.C(z77Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = z77Var.K1;
                z77 z77Var2 = new z77(i3, message, z77Var.C, fg7.s1(i3).d, fg7.s1(z77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                z77Var2.K5();
                this.u0.add(z77Var2);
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
            C = zcb.C(z77Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = z77Var.K1;
            z77 z77Var22 = new z77(i32, message, z77Var.C, fg7.s1(i32).d, fg7.s1(z77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            z77Var22.K5();
            this.u0.add(z77Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            u77 u77Var = new u77();
            this.v0 = u77Var;
            u77Var.d.addAll(this.u0);
            u77Var.a = ((z77) this.u0.get(0)).c1();
            u77Var.a();
        }
        b77 b77Var = new b77(z08Var, context);
        this.s0 = b77Var;
        addView(b77Var, rxe.c(-1.0f, -1));
        c77 c77Var = new c77(z08Var, context, this.F0);
        this.t0 = c77Var;
        c77Var.setAdapter(new f77(z08Var, context, em0Var, y00Var, z));
        g77 g77Var = new g77(z08Var, (byte) 0);
        g77Var.O = new nr1(z08Var, (byte) 8);
        c77Var.setLayoutManager(g77Var);
        c77Var.i(new or1((byte) 8));
        b77Var.addView(c77Var, rxe.c(-1.0f, -1));
        if (y00Var != null && y00Var.g) {
            dl3 dl3Var = new dl3(z08Var, (byte) 26);
            ew4 ew4Var2 = new ew4(z08Var, (byte) 18);
            y00Var.b = dl3Var;
            y00Var.c = ew4Var2;
            TextureView textureView = (TextureView) y00Var.a;
            if (textureView != null) {
                dl3Var.a(textureView);
            }
            if (y00Var.d && (ew4Var = (ew4) y00Var.c) != null) {
                ew4Var.a(Integer.valueOf(y00Var.e), Integer.valueOf(y00Var.f));
            }
        }
        k();
    }

    public yc2 getCell() {
        c77 c77Var = this.t0;
        if (c77Var != null) {
            for (int i = 0; i < c77Var.getChildCount(); i++) {
                if (c77Var.getChildAt(i) instanceof yc2) {
                    return (yc2) c77Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    public static yc2 q(z08 z08Var) {
        return z08Var.getCell();
    }

    @Override
    public final n54 a() {
        return new i77(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public na9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new na9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - gl.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - gl.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + gl.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + gl.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j77.onMeasure(int, int):void");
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
            c77 c77Var = this.t0;
            if (i < c77Var.getChildCount()) {
                View childAt = c77Var.getChildAt(i);
                boolean z = childAt instanceof yc2;
                b77 b77Var = this.s0;
                if (z) {
                    yc2 yc2Var = (yc2) childAt;
                    if (yc2Var.getMessageObject() != null && yc2Var.getMessageObject().g4() && yc2Var.getPhotoImage() != null) {
                        f = yc2Var.getX() + b77Var.getX() + yc2Var.getPhotoImage().L0;
                        f2 = yc2Var.getPhotoImage().w() + yc2Var.getX() + b77Var.getX();
                        M = yc2Var.getY() + b77Var.getY() + yc2Var.getPhotoImage().M0;
                        y = yc2Var.getPhotoImage().x() + yc2Var.getY() + b77Var.getY();
                    } else {
                        float x = childAt.getX() + b77Var.getX() + yc2Var.getBackgroundDrawableLeft() + gl.M(1.0f);
                        if (this.v0 == null) {
                            x += gl.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + b77Var.getX()) + yc2Var.getBackgroundDrawableRight()) - gl.M(1.66f);
                        float y2 = childAt.getY() + b77Var.getY() + yc2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + b77Var.getY()) + yc2Var.getBackgroundDrawableBottom()) - gl.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = gl.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof rl1) {
                    rl1 rl1Var = (rl1) childAt;
                    if (rl1Var.S()) {
                        float x3 = rl1Var.getX() + b77Var.getX() + rl1Var.getBoundsLeft();
                        float x4 = rl1Var.getX() + b77Var.getX() + rl1Var.getBoundsRight();
                        float y3 = rl1Var.getY() + b77Var.getY();
                        float y4 = rl1Var.getY() + b77Var.getY() + rl1Var.getMeasuredHeight();
                        f3 = Math.min(Math.min(f3, x3), x4);
                        f6 = Math.max(Math.max(f6, x3), x4);
                        f5 = Math.min(Math.min(f5, y3), y4);
                        f4 = Math.max(Math.max(f4, y3), y4);
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return gl.M(sja.U0);
            }
        }
    }

    public final void s() {
        c77 c77Var = this.t0;
        c77Var.invalidate();
        for (int i = 0; i < c77Var.getChildCount(); i++) {
            c77Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.zcb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j77.setupTheme(zcb):void");
    }
}

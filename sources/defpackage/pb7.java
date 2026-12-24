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
public abstract class pb7 extends e74 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final nb7 F0;
    public eb7 G0;
    public eb7 H0;
    public eb7 I0;
    public eb7 J0;
    public eb7 K0;
    public eb7 L0;
    public eb7 M0;
    public eb7 N0;
    public final ib7 s0;
    public final jb7 t0;
    public final ArrayList u0;
    public final ac7 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public pb7(Context context, PointF pointF, ArrayList arrayList, an0 an0Var, boolean z, v10 v10Var) {
        super(context, pointF);
        ny4 ny4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = p0c.I.o();
        this.E0 = new SparseIntArray();
        c78 c78Var = (c78) this;
        this.F0 = new nb7(c78Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            fc7 fc7Var = (fc7) arrayList.get(i);
            TLRPC.Message message2 = fc7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = hkb.C(fc7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = fc7Var.K1;
                fc7 fc7Var2 = new fc7(i3, message, fc7Var.C, pk7.u1(i3).d, pk7.u1(fc7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                fc7Var2.X5();
                this.u0.add(fc7Var2);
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
            C = hkb.C(fc7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = fc7Var.K1;
            fc7 fc7Var22 = new fc7(i32, message, fc7Var.C, pk7.u1(i32).d, pk7.u1(fc7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            fc7Var22.X5();
            this.u0.add(fc7Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            ac7 ac7Var = new ac7();
            this.v0 = ac7Var;
            ac7Var.d.addAll(this.u0);
            ac7Var.a = ((fc7) this.u0.get(0)).g1();
            ac7Var.a();
        }
        ib7 ib7Var = new ib7(c78Var, context);
        this.s0 = ib7Var;
        addView(ib7Var, o6f.c(-1.0f, -1));
        jb7 jb7Var = new jb7(c78Var, context, this.F0);
        this.t0 = jb7Var;
        jb7Var.setAdapter(new lb7(c78Var, context, an0Var, v10Var, z));
        mb7 mb7Var = new mb7(c78Var, (byte) 0);
        mb7Var.O = new es0(c78Var, (byte) 9);
        jb7Var.setLayoutManager(mb7Var);
        jb7Var.i(new ej3((byte) 7));
        ib7Var.addView(jb7Var, o6f.c(-1.0f, -1));
        if (v10Var != null && v10Var.g) {
            zh3 zh3Var = new zh3(c78Var, (byte) 28);
            ny4 ny4Var2 = new ny4(c78Var, (byte) 18);
            v10Var.b = zh3Var;
            v10Var.c = ny4Var2;
            TextureView textureView = (TextureView) v10Var.a;
            if (textureView != null) {
                zh3Var.a(textureView);
            }
            if (v10Var.d && (ny4Var = (ny4) v10Var.c) != null) {
                ny4Var.a(Integer.valueOf(v10Var.e), Integer.valueOf(v10Var.f));
            }
        }
        k();
    }

    public yd2 getCell() {
        jb7 jb7Var = this.t0;
        if (jb7Var != null) {
            for (int i = 0; i < jb7Var.getChildCount(); i++) {
                if (jb7Var.getChildAt(i) instanceof yd2) {
                    return (yd2) jb7Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final d74 a() {
        return new ob7(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public yg9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new yg9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - bm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - bm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + bm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + bm.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb7.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        q6b q6bVar;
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
            jb7 jb7Var = this.t0;
            if (i < jb7Var.getChildCount()) {
                View childAt = jb7Var.getChildAt(i);
                boolean z = childAt instanceof yd2;
                ib7 ib7Var = this.s0;
                if (z) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject() != null && yd2Var.getMessageObject().q4() && yd2Var.getPhotoImage() != null) {
                        f = yd2Var.getX() + ib7Var.getX() + yd2Var.getPhotoImage().L0;
                        f2 = yd2Var.getPhotoImage().v() + yd2Var.getX() + ib7Var.getX();
                        M = yd2Var.getY() + ib7Var.getY() + yd2Var.getPhotoImage().M0;
                        y = yd2Var.getPhotoImage().w() + yd2Var.getY() + ib7Var.getY();
                    } else {
                        float x = childAt.getX() + ib7Var.getX() + yd2Var.getBackgroundDrawableLeft() + bm.M(1.0f);
                        if (this.v0 == null) {
                            x += bm.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + ib7Var.getX()) + yd2Var.getBackgroundDrawableRight()) - bm.M(1.66f);
                        float y2 = childAt.getY() + ib7Var.getY() + yd2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + ib7Var.getY()) + yd2Var.getBackgroundDrawableBottom()) - bm.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = bm.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof im1) {
                    im1 im1Var = (im1) childAt;
                    if (im1Var instanceof ih2) {
                        ih2 ih2Var = (ih2) im1Var;
                        if (ih2Var.y0 != null && (q6bVar = ih2Var.E0) != null && q6bVar.Q != null) {
                            float x3 = im1Var.getX() + ib7Var.getX() + im1Var.getBoundsLeft();
                            float x4 = im1Var.getX() + ib7Var.getX() + im1Var.getBoundsRight();
                            float y3 = im1Var.getY() + ib7Var.getY();
                            float y4 = im1Var.getY() + ib7Var.getY() + im1Var.getMeasuredHeight();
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
                return bm.M(hqa.V0);
            }
        }
    }

    public final void s() {
        jb7 jb7Var = this.t0;
        jb7Var.invalidate();
        for (int i = 0; i < jb7Var.getChildCount(); i++) {
            jb7Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.hkb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb7.setupTheme(hkb):void");
    }
}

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
public abstract class m97 extends p64 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final k97 F0;
    public b97 G0;
    public b97 H0;
    public b97 I0;
    public b97 J0;
    public b97 K0;
    public b97 L0;
    public b97 M0;
    public b97 N0;
    public final e97 s0;
    public final f97 t0;
    public final ArrayList u0;
    public final x97 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public m97(Context context, PointF pointF, ArrayList arrayList, cn0 cn0Var, boolean z, v10 v10Var) {
        super(context, pointF);
        qx4 qx4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = jwb.I.o();
        this.E0 = new SparseIntArray();
        c48 c48Var = (c48) this;
        this.F0 = new k97(c48Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            ca7 ca7Var = (ca7) arrayList.get(i);
            TLRPC.Message message2 = ca7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = kgb.C(ca7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = ca7Var.K1;
                ca7 ca7Var2 = new ca7(i3, message, ca7Var.C, li7.s1(i3).d, li7.s1(ca7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                ca7Var2.N5();
                this.u0.add(ca7Var2);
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
            C = kgb.C(ca7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = ca7Var.K1;
            ca7 ca7Var22 = new ca7(i32, message, ca7Var.C, li7.s1(i32).d, li7.s1(ca7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            ca7Var22.N5();
            this.u0.add(ca7Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            x97 x97Var = new x97();
            this.v0 = x97Var;
            x97Var.d.addAll(this.u0);
            x97Var.a = ((ca7) this.u0.get(0)).d1();
            x97Var.a();
        }
        e97 e97Var = new e97(c48Var, context);
        this.s0 = e97Var;
        addView(e97Var, b1f.c(-1.0f, -1));
        f97 f97Var = new f97(c48Var, context, this.F0);
        this.t0 = f97Var;
        f97Var.setAdapter(new i97(c48Var, context, cn0Var, v10Var, z));
        j97 j97Var = new j97(c48Var, (byte) 0);
        j97Var.O = new js1(c48Var, (byte) 8);
        f97Var.setLayoutManager(j97Var);
        f97Var.i(new ks1((byte) 8));
        e97Var.addView(f97Var, b1f.c(-1.0f, -1));
        if (v10Var != null && v10Var.g) {
            fm3 fm3Var = new fm3(c48Var, (byte) 26);
            qx4 qx4Var2 = new qx4(c48Var, (byte) 18);
            v10Var.b = fm3Var;
            v10Var.c = qx4Var2;
            TextureView textureView = (TextureView) v10Var.a;
            if (textureView != null) {
                fm3Var.a(textureView);
            }
            if (v10Var.d && (qx4Var = (qx4) v10Var.c) != null) {
                qx4Var.a(Integer.valueOf(v10Var.e), Integer.valueOf(v10Var.f));
            }
        }
        k();
    }

    public td2 getCell() {
        f97 f97Var = this.t0;
        if (f97Var != null) {
            for (int i = 0; i < f97Var.getChildCount(); i++) {
                if (f97Var.getChildAt(i) instanceof td2) {
                    return (td2) f97Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    public static td2 q(c48 c48Var) {
        return c48Var.getCell();
    }

    @Override
    public final o64 a() {
        return new l97(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public vd9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new vd9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - am.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - am.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + am.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + am.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m97.onMeasure(int, int):void");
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
            f97 f97Var = this.t0;
            if (i < f97Var.getChildCount()) {
                View childAt = f97Var.getChildAt(i);
                boolean z = childAt instanceof td2;
                e97 e97Var = this.s0;
                if (z) {
                    td2 td2Var = (td2) childAt;
                    if (td2Var.getMessageObject() != null && td2Var.getMessageObject().h4() && td2Var.getPhotoImage() != null) {
                        f = td2Var.getX() + e97Var.getX() + td2Var.getPhotoImage().L0;
                        f2 = td2Var.getPhotoImage().w() + td2Var.getX() + e97Var.getX();
                        M = td2Var.getY() + e97Var.getY() + td2Var.getPhotoImage().M0;
                        y = td2Var.getPhotoImage().x() + td2Var.getY() + e97Var.getY();
                    } else {
                        float x = childAt.getX() + e97Var.getX() + td2Var.getBackgroundDrawableLeft() + am.M(1.0f);
                        if (this.v0 == null) {
                            x += am.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + e97Var.getX()) + td2Var.getBackgroundDrawableRight()) - am.M(1.66f);
                        float y2 = childAt.getY() + e97Var.getY() + td2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + e97Var.getY()) + td2Var.getBackgroundDrawableBottom()) - am.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = am.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof mm1) {
                    mm1 mm1Var = (mm1) childAt;
                    if (mm1Var.R()) {
                        float x3 = mm1Var.getX() + e97Var.getX() + mm1Var.getBoundsLeft();
                        float x4 = mm1Var.getX() + e97Var.getX() + mm1Var.getBoundsRight();
                        float y3 = mm1Var.getY() + e97Var.getY();
                        float y4 = mm1Var.getY() + e97Var.getY() + mm1Var.getMeasuredHeight();
                        f3 = Math.min(Math.min(f3, x3), x4);
                        f6 = Math.max(Math.max(f6, x3), x4);
                        f5 = Math.min(Math.min(f5, y3), y4);
                        f4 = Math.max(Math.max(f4, y3), y4);
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return am.M(uma.T0);
            }
        }
    }

    public final void s() {
        f97 f97Var = this.t0;
        f97Var.invalidate();
        for (int i = 0; i < f97Var.getChildCount(); i++) {
            f97Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.kgb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m97.setupTheme(kgb):void");
    }
}

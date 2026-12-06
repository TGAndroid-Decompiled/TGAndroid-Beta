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
public abstract class u87 extends n64 {
    public int A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public final SparseIntArray E0;
    public final s87 F0;
    public j87 G0;
    public j87 H0;
    public j87 I0;
    public j87 J0;
    public j87 K0;
    public j87 L0;
    public j87 M0;
    public j87 N0;
    public final m87 s0;
    public final n87 t0;
    public final ArrayList u0;
    public final f97 v0;
    public boolean w0;
    public boolean x0;
    public TextureView y0;
    public boolean z0;

    public u87(Context context, PointF pointF, ArrayList arrayList, wm0 wm0Var, boolean z, r10 r10Var) {
        super(context, pointF);
        ox4 ox4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.u0 = new ArrayList();
        this.A0 = 1;
        this.B0 = 1;
        this.C0 = true;
        this.D0 = svb.I.o();
        this.E0 = new SparseIntArray();
        h38 h38Var = (h38) this;
        this.F0 = new s87(h38Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            k97 k97Var = (k97) arrayList.get(i);
            TLRPC.Message message2 = k97Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = ufb.C(k97Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = k97Var.K1;
                k97 k97Var2 = new k97(i3, message, k97Var.C, qh7.s1(i3).d, qh7.s1(k97Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                k97Var2.M5();
                this.u0.add(k97Var2);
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
            C = ufb.C(k97Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = k97Var.K1;
            k97 k97Var22 = new k97(i32, message, k97Var.C, qh7.s1(i32).d, qh7.s1(k97Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            k97Var22.M5();
            this.u0.add(k97Var22);
        }
        this.v0 = null;
        if (this.u0.size() > 1) {
            f97 f97Var = new f97();
            this.v0 = f97Var;
            f97Var.d.addAll(this.u0);
            f97Var.a = ((k97) this.u0.get(0)).d1();
            f97Var.a();
        }
        m87 m87Var = new m87(h38Var, context);
        this.s0 = m87Var;
        addView(m87Var, n0f.c(-1.0f, -1));
        n87 n87Var = new n87(h38Var, context, this.F0);
        this.t0 = n87Var;
        n87Var.setAdapter(new q87(h38Var, context, wm0Var, r10Var, z));
        r87 r87Var = new r87(h38Var, (byte) 0);
        r87Var.O = new gs1(h38Var, (byte) 8);
        n87Var.setLayoutManager(r87Var);
        n87Var.i(new hs1((byte) 8));
        m87Var.addView(n87Var, n0f.c(-1.0f, -1));
        if (r10Var != null && r10Var.g) {
            cm3 cm3Var = new cm3(h38Var, (byte) 26);
            ox4 ox4Var2 = new ox4(h38Var, (byte) 18);
            r10Var.b = cm3Var;
            r10Var.c = ox4Var2;
            TextureView textureView = (TextureView) r10Var.a;
            if (textureView != null) {
                cm3Var.a(textureView);
            }
            if (r10Var.d && (ox4Var = (ox4) r10Var.c) != null) {
                ox4Var.a(Integer.valueOf(r10Var.e), Integer.valueOf(r10Var.f));
            }
        }
        k();
    }

    public qd2 getCell() {
        n87 n87Var = this.t0;
        if (n87Var != null) {
            for (int i = 0; i < n87Var.getChildCount(); i++) {
                if (n87Var.getChildAt(i) instanceof qd2) {
                    return (qd2) n87Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    public static qd2 q(h38 h38Var) {
        return h38Var.getCell();
    }

    @Override
    public final m64 a() {
        return new t87(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public zc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new zc9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - ul.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - ul.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + ul.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + ul.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u87.onMeasure(int, int):void");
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
            n87 n87Var = this.t0;
            if (i < n87Var.getChildCount()) {
                View childAt = n87Var.getChildAt(i);
                boolean z = childAt instanceof qd2;
                m87 m87Var = this.s0;
                if (z) {
                    qd2 qd2Var = (qd2) childAt;
                    if (qd2Var.getMessageObject() != null && qd2Var.getMessageObject().h4() && qd2Var.getPhotoImage() != null) {
                        f = qd2Var.getX() + m87Var.getX() + qd2Var.getPhotoImage().L0;
                        f2 = qd2Var.getPhotoImage().w() + qd2Var.getX() + m87Var.getX();
                        M = qd2Var.getY() + m87Var.getY() + qd2Var.getPhotoImage().M0;
                        y = qd2Var.getPhotoImage().x() + qd2Var.getY() + m87Var.getY();
                    } else {
                        float x = childAt.getX() + m87Var.getX() + qd2Var.getBackgroundDrawableLeft() + ul.M(1.0f);
                        if (this.v0 == null) {
                            x += ul.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + m87Var.getX()) + qd2Var.getBackgroundDrawableRight()) - ul.M(1.66f);
                        float y2 = childAt.getY() + m87Var.getY() + qd2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + m87Var.getY()) + qd2Var.getBackgroundDrawableBottom()) - ul.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = ul.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof km1) {
                    km1 km1Var = (km1) childAt;
                    if (km1Var.T()) {
                        float x3 = km1Var.getX() + m87Var.getX() + km1Var.getBoundsLeft();
                        float x4 = km1Var.getX() + m87Var.getX() + km1Var.getBoundsRight();
                        float y3 = km1Var.getY() + m87Var.getY();
                        float y4 = km1Var.getY() + m87Var.getY() + km1Var.getMeasuredHeight();
                        f3 = Math.min(Math.min(f3, x3), x4);
                        f6 = Math.max(Math.max(f6, x3), x4);
                        f5 = Math.min(Math.min(f5, y3), y4);
                        f4 = Math.max(Math.max(f4, y3), y4);
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return ul.M(fma.T0);
            }
        }
    }

    public final void s() {
        n87 n87Var = this.t0;
        n87Var.invalidate();
        for (int i = 0; i < n87Var.getChildCount(); i++) {
            n87Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.ufb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u87.setupTheme(ufb):void");
    }
}

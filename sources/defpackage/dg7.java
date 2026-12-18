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
public abstract class dg7 extends ca4 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final bg7 I0;
    public sf7 J0;
    public sf7 K0;
    public sf7 L0;
    public sf7 M0;
    public sf7 N0;
    public sf7 O0;
    public sf7 P0;
    public sf7 Q0;
    public final wf7 v0;
    public final xf7 w0;
    public final ArrayList x0;
    public final pg7 y0;
    public boolean z0;

    public dg7(Context context, PointF pointF, ArrayList arrayList, tn0 tn0Var, boolean z, f20 f20Var) {
        super(context, pointF);
        k25 k25Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        this.x0 = new ArrayList();
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = j6c.I.o();
        this.H0 = new SparseIntArray();
        zb8 zb8Var = (zb8) this;
        this.I0 = new bg7(zb8Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            ug7 ug7Var = (ug7) arrayList.get(i);
            TLRPC.Message message2 = ug7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = aqb.C(ug7Var);
                if (C != null && C.booleanValue() && (messageFwdHeader = message.fwd_from) != null && (peer = messageFwdHeader.from_id) != null) {
                    message.from_id = peer;
                    message.peer_id = peer;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = ug7Var.K1;
                ug7 ug7Var2 = new ug7(i3, message, ug7Var.C, ep7.s1(i3).d, ep7.s1(ug7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                ug7Var2.S5();
                this.x0.add(ug7Var2);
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
            C = aqb.C(ug7Var);
            if (C != null) {
                message.from_id = peer;
                message.peer_id = peer;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = ug7Var.K1;
            ug7 ug7Var22 = new ug7(i32, message, ug7Var.C, ep7.s1(i32).d, ep7.s1(ug7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            ug7Var22.S5();
            this.x0.add(ug7Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            pg7 pg7Var = new pg7();
            this.y0 = pg7Var;
            pg7Var.d.addAll(this.x0);
            pg7Var.a = ((ug7) this.x0.get(0)).d1();
            pg7Var.a();
        }
        wf7 wf7Var = new wf7(zb8Var, context);
        this.v0 = wf7Var;
        addView(wf7Var, zdf.c(-1.0f, -1));
        xf7 xf7Var = new xf7(zb8Var, context, this.I0);
        this.w0 = xf7Var;
        xf7Var.setAdapter(new zf7(zb8Var, context, tn0Var, f20Var, z));
        ag7 ag7Var = new ag7(zb8Var, (byte) 0);
        ag7Var.O = new ws0(zb8Var, (byte) 9);
        xf7Var.setLayoutManager(ag7Var);
        xf7Var.i(new bt1((byte) 8));
        wf7Var.addView(xf7Var, zdf.c(-1.0f, -1));
        if (f20Var != null && f20Var.g) {
            gp3 gp3Var = new gp3(zb8Var, (byte) 27);
            k25 k25Var2 = new k25(zb8Var, (byte) 18);
            f20Var.b = gp3Var;
            f20Var.c = k25Var2;
            TextureView textureView = (TextureView) f20Var.a;
            if (textureView != null) {
                gp3Var.a(textureView);
            }
            if (f20Var.d && (k25Var = (k25) f20Var.c) != null) {
                k25Var.a(Integer.valueOf(f20Var.e), Integer.valueOf(f20Var.f));
            }
        }
        k();
    }

    public bf2 getCell() {
        xf7 xf7Var = this.w0;
        if (xf7Var != null) {
            for (int i = 0; i < xf7Var.getChildCount(); i++) {
                if (xf7Var.getChildAt(i) instanceof bf2) {
                    return (bf2) xf7Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final ba4 a() {
        return new cg7(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public yl9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new yl9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - cm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - cm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + cm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + cm.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg7.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        rcb rcbVar;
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
            xf7 xf7Var = this.w0;
            if (i < xf7Var.getChildCount()) {
                View childAt = xf7Var.getChildAt(i);
                boolean z = childAt instanceof bf2;
                wf7 wf7Var = this.v0;
                if (z) {
                    bf2 bf2Var = (bf2) childAt;
                    if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().l4() && bf2Var.getPhotoImage() != null) {
                        f = bf2Var.getX() + wf7Var.getX() + bf2Var.getPhotoImage().O0;
                        f2 = bf2Var.getPhotoImage().v() + bf2Var.getX() + wf7Var.getX();
                        M = bf2Var.getY() + wf7Var.getY() + bf2Var.getPhotoImage().P0;
                        y = bf2Var.getPhotoImage().w() + bf2Var.getY() + wf7Var.getY();
                    } else {
                        float x = childAt.getX() + wf7Var.getX() + bf2Var.getBackgroundDrawableLeft() + cm.M(1.0f);
                        if (this.y0 == null) {
                            x += cm.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + wf7Var.getX()) + bf2Var.getBackgroundDrawableRight()) - cm.M(1.66f);
                        float y2 = childAt.getY() + wf7Var.getY() + bf2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + wf7Var.getY()) + bf2Var.getBackgroundDrawableBottom()) - cm.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = cm.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof hn1) {
                    hn1 hn1Var = (hn1) childAt;
                    if (hn1Var instanceof li2) {
                        li2 li2Var = (li2) hn1Var;
                        if (li2Var.B0 != null && (rcbVar = li2Var.H0) != null && rcbVar.Q != null) {
                            float x3 = hn1Var.getX() + wf7Var.getX() + hn1Var.getBoundsLeft();
                            float x4 = hn1Var.getX() + wf7Var.getX() + hn1Var.getBoundsRight();
                            float y3 = hn1Var.getY() + wf7Var.getY();
                            float y4 = hn1Var.getY() + wf7Var.getY() + hn1Var.getMeasuredHeight();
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
                return cm.M(hwa.U0);
            }
        }
    }

    public final void s() {
        xf7 xf7Var = this.w0;
        xf7Var.invalidate();
        for (int i = 0; i < xf7Var.getChildCount(); i++) {
            xf7Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.aqb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg7.setupTheme(aqb):void");
    }
}

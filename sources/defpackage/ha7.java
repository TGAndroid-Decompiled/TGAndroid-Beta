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
public abstract class ha7 extends n74 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final fa7 I0;
    public x97 J0;
    public x97 K0;
    public x97 L0;
    public x97 M0;
    public x97 N0;
    public x97 O0;
    public x97 P0;
    public x97 Q0;
    public final aa7 v0;
    public final ba7 w0;
    public final ArrayList x0;
    public final ra7 y0;
    public boolean z0;

    public ha7(Context context, PointF pointF, ArrayList arrayList, tn0 tn0Var, boolean z, p20 p20Var) {
        super(context, pointF);
        iz4 iz4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        hfc hfcVar;
        cic cicVar;
        this.x0 = new ArrayList();
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = aje.I.o();
        this.H0 = new SparseIntArray();
        q58 q58Var = (q58) this;
        this.I0 = new fa7(q58Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            xa7 xa7Var = (xa7) arrayList.get(i);
            TLRPC.Message message2 = xa7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = kgb.C(xa7Var);
                if (C != null && C.booleanValue() && (hfcVar = message.fwd_from) != null && (cicVar = hfcVar.from_id) != null) {
                    message.from_id = cicVar;
                    message.peer_id = cicVar;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = xa7Var.K1;
                xa7 xa7Var2 = new xa7(i3, message, xa7Var.C, gj7.w1(i3).d, gj7.w1(xa7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                xa7Var2.a6();
                this.x0.add(xa7Var2);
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
            C = kgb.C(xa7Var);
            if (C != null) {
                message.from_id = cicVar;
                message.peer_id = cicVar;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = xa7Var.K1;
            xa7 xa7Var22 = new xa7(i32, message, xa7Var.C, gj7.w1(i32).d, gj7.w1(xa7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            xa7Var22.a6();
            this.x0.add(xa7Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            ra7 ra7Var = new ra7();
            this.y0 = ra7Var;
            ra7Var.d.addAll(this.x0);
            ra7Var.a = ((xa7) this.x0.get(0)).h1();
            ra7Var.a();
        }
        aa7 aa7Var = new aa7(q58Var, context);
        this.v0 = aa7Var;
        addView(aa7Var, nqh.c(-1.0f, -1));
        ba7 ba7Var = new ba7(q58Var, context, this.I0);
        this.w0 = ba7Var;
        ba7Var.setAdapter(new da7(q58Var, context, tn0Var, p20Var, z));
        ea7 ea7Var = new ea7(q58Var, (byte) 0);
        ea7Var.O = new ts0(q58Var, (byte) 10);
        ba7Var.setLayoutManager(ea7Var);
        ba7Var.i(new tj3((byte) 8));
        aa7Var.addView(ba7Var, nqh.c(-1.0f, -1));
        if (p20Var != null && p20Var.g) {
            en3 en3Var = new en3(q58Var, (byte) 28);
            iz4 iz4Var2 = new iz4(q58Var, (byte) 18);
            p20Var.b = en3Var;
            p20Var.c = iz4Var2;
            TextureView textureView = (TextureView) p20Var.a;
            if (textureView != null) {
                en3Var.a(textureView);
            }
            if (p20Var.d && (iz4Var = (iz4) p20Var.c) != null) {
                iz4Var.a(Integer.valueOf(p20Var.e), Integer.valueOf(p20Var.f));
            }
        }
        k();
    }

    public od2 getCell() {
        ba7 ba7Var = this.w0;
        if (ba7Var != null) {
            for (int i = 0; i < ba7Var.getChildCount(); i++) {
                if (ba7Var.getChildAt(i) instanceof od2) {
                    return (od2) ba7Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final m74 a() {
        return new ga7(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public ie9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new ie9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - nm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - nm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + nm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + nm.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha7.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        e3b e3bVar;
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
            ba7 ba7Var = this.w0;
            if (i < ba7Var.getChildCount()) {
                View childAt = ba7Var.getChildAt(i);
                boolean z = childAt instanceof od2;
                aa7 aa7Var = this.v0;
                if (z) {
                    od2 od2Var = (od2) childAt;
                    if (od2Var.getMessageObject() != null && od2Var.getMessageObject().t4() && od2Var.getPhotoImage() != null) {
                        f = od2Var.getX() + aa7Var.getX() + od2Var.getPhotoImage().O0;
                        f2 = od2Var.getPhotoImage().v() + od2Var.getX() + aa7Var.getX();
                        M = od2Var.getY() + aa7Var.getY() + od2Var.getPhotoImage().P0;
                        y = od2Var.getPhotoImage().w() + od2Var.getY() + aa7Var.getY();
                    } else {
                        float x = childAt.getX() + aa7Var.getX() + od2Var.getBackgroundDrawableLeft() + nm.M(1.0f);
                        if (this.y0 == null) {
                            x += nm.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + aa7Var.getX()) + od2Var.getBackgroundDrawableRight()) - nm.M(1.66f);
                        float y2 = childAt.getY() + aa7Var.getY() + od2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + aa7Var.getY()) + od2Var.getBackgroundDrawableBottom()) - nm.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = nm.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof om1) {
                    om1 om1Var = (om1) childAt;
                    if (om1Var instanceof tg2) {
                        tg2 tg2Var = (tg2) om1Var;
                        if (tg2Var.B0 != null && (e3bVar = tg2Var.H0) != null && e3bVar.Q != null) {
                            float x3 = om1Var.getX() + aa7Var.getX() + om1Var.getBoundsLeft();
                            float x4 = om1Var.getX() + aa7Var.getX() + om1Var.getBoundsRight();
                            float y3 = om1Var.getY() + aa7Var.getY();
                            float y4 = om1Var.getY() + aa7Var.getY() + om1Var.getMeasuredHeight();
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
                return nm.M(fna.U0);
            }
        }
    }

    public final void s() {
        ba7 ba7Var = this.w0;
        ba7Var.invalidate();
        for (int i = 0; i < ba7Var.getChildCount(); i++) {
            ba7Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.kgb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha7.setupTheme(kgb):void");
    }
}

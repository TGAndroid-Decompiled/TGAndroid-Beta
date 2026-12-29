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
public abstract class nb7 extends o74 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final lb7 I0;
    public db7 J0;
    public db7 K0;
    public db7 L0;
    public db7 M0;
    public db7 N0;
    public db7 O0;
    public db7 P0;
    public db7 Q0;
    public final gb7 v0;
    public final hb7 w0;
    public final ArrayList x0;
    public final xb7 y0;
    public boolean z0;

    public nb7(Context context, PointF pointF, ArrayList arrayList, tn0 tn0Var, boolean z, p20 p20Var) {
        super(context, pointF);
        jz4 jz4Var;
        TLRPC.Message message;
        TLRPC.Message tL_messageService;
        Boolean C;
        zhc zhcVar;
        ukc ukcVar;
        this.x0 = new ArrayList();
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = yle.I.o();
        this.H0 = new SparseIntArray();
        i78 i78Var = (i78) this;
        this.I0 = new lb7(i78Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            dc7 dc7Var = (dc7) arrayList.get(i);
            TLRPC.Message message2 = dc7Var.k;
            int i2 = message2.date;
            if (message2 instanceof TLRPC.TL_message) {
                tL_messageService = new TLRPC.TL_message();
            } else if (message2 instanceof TLRPC.TL_messageService) {
                tL_messageService = new TLRPC.TL_messageService();
            } else {
                message = message2;
                C = fib.C(dc7Var);
                if (C != null && C.booleanValue() && (zhcVar = message.fwd_from) != null && (ukcVar = zhcVar.from_id) != null) {
                    message.from_id = ukcVar;
                    message.peer_id = ukcVar;
                    message.flags &= -5;
                    message.fwd_from = null;
                }
                message.voiceTranscriptionOpen = false;
                int i3 = dc7Var.K1;
                dc7 dc7Var2 = new dc7(i3, message, dc7Var.C, mk7.w1(i3).d, mk7.w1(dc7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                dc7Var2.b6();
                this.x0.add(dc7Var2);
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
            C = fib.C(dc7Var);
            if (C != null) {
                message.from_id = ukcVar;
                message.peer_id = ukcVar;
                message.flags &= -5;
                message.fwd_from = null;
            }
            message.voiceTranscriptionOpen = false;
            int i32 = dc7Var.K1;
            dc7 dc7Var22 = new dc7(i32, message, dc7Var.C, mk7.w1(i32).d, mk7.w1(dc7Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            dc7Var22.b6();
            this.x0.add(dc7Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            xb7 xb7Var = new xb7();
            this.y0 = xb7Var;
            xb7Var.d.addAll(this.x0);
            xb7Var.a = ((dc7) this.x0.get(0)).h1();
            xb7Var.a();
        }
        gb7 gb7Var = new gb7(i78Var, context);
        this.v0 = gb7Var;
        addView(gb7Var, euh.c(-1.0f, -1));
        hb7 hb7Var = new hb7(i78Var, context, this.I0);
        this.w0 = hb7Var;
        hb7Var.setAdapter(new jb7(i78Var, context, tn0Var, p20Var, z));
        kb7 kb7Var = new kb7(i78Var, (byte) 0);
        kb7Var.O = new ts0(i78Var, (byte) 10);
        hb7Var.setLayoutManager(kb7Var);
        hb7Var.i(new uj3((byte) 8));
        gb7Var.addView(hb7Var, euh.c(-1.0f, -1));
        if (p20Var != null && p20Var.g) {
            fn3 fn3Var = new fn3(i78Var, (byte) 28);
            jz4 jz4Var2 = new jz4(i78Var, (byte) 18);
            p20Var.b = fn3Var;
            p20Var.c = jz4Var2;
            TextureView textureView = (TextureView) p20Var.a;
            if (textureView != null) {
                fn3Var.a(textureView);
            }
            if (p20Var.d && (jz4Var = (jz4) p20Var.c) != null) {
                jz4Var.a(Integer.valueOf(p20Var.e), Integer.valueOf(p20Var.f));
            }
        }
        k();
    }

    public pd2 getCell() {
        hb7 hb7Var = this.w0;
        if (hb7Var != null) {
            for (int i = 0; i < hb7Var.getChildCount(); i++) {
                if (hb7Var.getChildAt(i) instanceof pd2) {
                    return (pd2) hb7Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final n74 a() {
        return new mb7(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new ag9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - nm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - nm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + nm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + nm.M(71.0f));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb7.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        x4b x4bVar;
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
            hb7 hb7Var = this.w0;
            if (i < hb7Var.getChildCount()) {
                View childAt = hb7Var.getChildAt(i);
                boolean z = childAt instanceof pd2;
                gb7 gb7Var = this.v0;
                if (z) {
                    pd2 pd2Var = (pd2) childAt;
                    if (pd2Var.getMessageObject() != null && pd2Var.getMessageObject().u4() && pd2Var.getPhotoImage() != null) {
                        f = pd2Var.getX() + gb7Var.getX() + pd2Var.getPhotoImage().O0;
                        f2 = pd2Var.getPhotoImage().v() + pd2Var.getX() + gb7Var.getX();
                        M = pd2Var.getY() + gb7Var.getY() + pd2Var.getPhotoImage().P0;
                        y = pd2Var.getPhotoImage().w() + pd2Var.getY() + gb7Var.getY();
                    } else {
                        float x = childAt.getX() + gb7Var.getX() + pd2Var.getBackgroundDrawableLeft() + nm.M(1.0f);
                        if (this.y0 == null) {
                            x += nm.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + gb7Var.getX()) + pd2Var.getBackgroundDrawableRight()) - nm.M(1.66f);
                        float y2 = childAt.getY() + gb7Var.getY() + pd2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + gb7Var.getY()) + pd2Var.getBackgroundDrawableBottom()) - nm.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = nm.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    if (pm1Var instanceof ug2) {
                        ug2 ug2Var = (ug2) pm1Var;
                        if (ug2Var.B0 != null && (x4bVar = ug2Var.H0) != null && x4bVar.Q != null) {
                            float x3 = pm1Var.getX() + gb7Var.getX() + pm1Var.getBoundsLeft();
                            float x4 = pm1Var.getX() + gb7Var.getX() + pm1Var.getBoundsRight();
                            float y3 = pm1Var.getY() + gb7Var.getY();
                            float y4 = pm1Var.getY() + gb7Var.getY() + pm1Var.getMeasuredHeight();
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
                return nm.M(apa.U0);
            }
        }
    }

    public final void s() {
        hb7 hb7Var = this.w0;
        hb7Var.invalidate();
        for (int i = 0; i < hb7Var.getChildCount(); i++) {
            hb7Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.fib r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb7.setupTheme(fib):void");
    }
}

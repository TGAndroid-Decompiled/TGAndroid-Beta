package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class mp6 implements Runnable {
    public final byte a = 0;
    public final MediaController b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final k97 h;
    public final a77 n;
    public final a77 r;
    public final TL_stories.StoryItem s;
    public final Object w;

    public mp6(MediaController mediaController, int i, int i2, long j, long j2, k97 k97Var, a77 a77Var, a77 a77Var2, TL_stories.StoryItem storyItem, u8a u8aVar) {
        this.b = mediaController;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = k97Var;
        this.n = a77Var;
        this.r = a77Var2;
        this.s = storyItem;
        this.w = u8aVar;
    }

    @Override
    public final void run() {
        long b2;
        String absolutePath;
        byte b = this.a;
        Object obj = this.w;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, (u8a) obj);
                return;
            default:
                lu6 lu6Var = (lu6) obj;
                long j = this.e;
                long j2 = this.f;
                k97 k97Var = this.h;
                a77 a77Var = this.r;
                TL_stories.StoryItem storyItem = this.s;
                MediaController.l0(true);
                MediaController mediaController = this.b;
                mediaController.C1 = (byte) 0;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                mediaController.g1 = tL_document;
                mediaController.h1 = this.c;
                tL_document.dc_id = Integer.MIN_VALUE;
                tL_document.id = lu6Var.e;
                int i = this.d;
                tL_document.user_id = wec.h(i).e();
                TLRPC.TL_document tL_document2 = mediaController.g1;
                tL_document2.mime_type = "audio/ogg";
                tL_document2.file_reference = new byte[0];
                qia.x();
                mediaController.k1 = new File(lu6Var.a);
                zc4.A(4).mkdirs();
                File file = mediaController.k1;
                Set set = t60.a;
                if (file != null && (absolutePath = file.getAbsolutePath()) != null) {
                    t60.a.add(absolutePath);
                }
                byte[] bArr = null;
                try {
                    mediaController.e1 = true;
                    mediaController.l1 = lu6Var.d;
                    mediaController.m1 = lu6Var.c;
                    mediaController.w1 = lu6Var.b;
                    mediaController.v1 = lu6Var.f;
                    mediaController.n1 = j;
                    mediaController.p1 = j2;
                    mediaController.q1 = k97Var;
                    a77 a77Var2 = this.n;
                    if (a77Var2 == null) {
                        b2 = 0;
                    } else {
                        b2 = a77.b2(mediaController.i1, a77Var2.k, false, false);
                    }
                    mediaController.o1 = b2;
                    mediaController.i1 = i;
                    mediaController.r1 = a77Var;
                    mediaController.s1 = a77Var2;
                    mediaController.t1 = storyItem;
                    mediaController.u1 = mediaController.u1;
                    TLRPC.TL_document tL_document3 = mediaController.g1;
                    File file2 = mediaController.k1;
                    if (file2.exists()) {
                        bArr = MediaController.getWaveform(file2.getAbsolutePath());
                    }
                    hl.d3(new ly4(mediaController, file2, tL_document3, bArr, lu6Var, (byte) 20));
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    mediaController.g1 = null;
                    t60.b(mediaController.k1);
                    mediaController.k1.delete();
                    mediaController.k1 = null;
                    try {
                        mediaController.f1.release();
                        mediaController.f1 = null;
                    } catch (Exception e2) {
                        ed4.g(e2, true);
                    }
                    MediaController.l0(false);
                    hl.d3(new tb2(mediaController, i, j, (byte) 2));
                    return;
                }
        }
    }

    public mp6(MediaController mediaController, int i, lu6 lu6Var, int i2, long j, long j2, k97 k97Var, a77 a77Var, a77 a77Var2, TL_stories.StoryItem storyItem) {
        this.b = mediaController;
        this.c = i;
        this.w = lu6Var;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = k97Var;
        this.n = a77Var;
        this.r = a77Var2;
        this.s = storyItem;
    }
}

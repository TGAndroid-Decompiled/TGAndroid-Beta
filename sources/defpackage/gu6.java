package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public interface gu6 {
    void e(int i, w63 w63Var, long j, int i2);

    void f(int i, int i2, int i3, long j);

    void flush();

    void g(int i);

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    void h();

    boolean i(zd3 zd3Var);

    void j(int i, long j);

    int k();

    int l(MediaCodec.BufferInfo bufferInfo);

    void m(e4c e4cVar);

    void n(int i);

    void o(Surface surface);

    void p(ArrayList arrayList);

    void q(wu6 wu6Var, Handler handler);

    void r(ArrayList arrayList);

    void release();

    void setParameters(Bundle bundle);
}

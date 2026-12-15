package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public interface et6 {
    void e(int i, b73 b73Var, long j, int i2);

    void flush();

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    void j(int i, int i2, int i3, long j);

    void k(int i);

    void l();

    void m(int i, long j);

    int n();

    int o(MediaCodec.BufferInfo bufferInfo);

    boolean p(w64 w64Var);

    void q(u1c u1cVar);

    void r(int i);

    void release();

    void s(Surface surface);

    void setParameters(Bundle bundle);

    void t(ArrayList arrayList);

    void u(vt6 vt6Var, Handler handler);

    void v(ArrayList arrayList);
}

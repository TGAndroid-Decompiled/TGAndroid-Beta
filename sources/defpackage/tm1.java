package defpackage;

import android.content.Context;
import android.text.style.CharacterStyle;
public final class tm1 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tm1(cv1 cv1Var, int i, int i2, CharacterStyle characterStyle, ec2 ec2Var) {
        this.d = cv1Var;
        this.b = i;
        this.c = i2;
        this.e = characterStyle;
        this.f = ec2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        byte b2 = this.c;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj3;
                cv1Var.mc = i;
                cv1Var.nc = b2;
                cv1Var.oc = (CharacterStyle) obj2;
                ((ec2) obj).invalidate();
                return;
            default:
                rtc rtcVar = (rtc) obj;
                gl.d3(new nvb((utc) obj3, new qtc(((Context) obj2).getApplicationContext(), i, b2, rtcVar), rtcVar, (byte) 28));
                return;
        }
    }

    public tm1(utc utcVar, Context context, int i, int i2, rtc rtcVar) {
        this.d = utcVar;
        this.e = context;
        this.b = i;
        this.c = i2;
        this.f = rtcVar;
    }
}
